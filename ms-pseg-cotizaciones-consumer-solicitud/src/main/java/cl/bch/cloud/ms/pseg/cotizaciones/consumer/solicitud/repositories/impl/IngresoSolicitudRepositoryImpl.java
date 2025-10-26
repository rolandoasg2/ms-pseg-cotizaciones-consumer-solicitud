package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;
 
import com.fasterxml.jackson.databind.ObjectMapper;
 
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudRequestDto.ContratanteDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresoSolicitudRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
 
 
/**
* Implementación del repositorio para invocar el procedimiento almacenado pcseSPIngresoSolicitud.
* <p>
* Entrada:
* - p_id_usuario (String): Identificador del usuario.
* - p_tipo_usuario (String): Tipo de usuario (E, C, etc.).
* - p_json (CLOB): JSON completo serializado desde IngresoSolicitudRequestDto, incluye:
*      - id_rubro (Long): Identificador del rubro.
*      - id_tipo_seguro (Long): Identificador del tipo de seguro.
*      - contratante (Objeto): Datos del contratante.
* <p>
* Salida:
* - IngresoSolicitudResponseDto: Contiene ID generado, estado general y detalle de creación.
* <p>
* Normaliza la respuesta según vcEstado (200 para OK, 400 para errores).
*/
 
 
@Repository
public class IngresoSolicitudRepositoryImpl implements IngresoSolicitudRepository {
 
 
	 /**
	     * Invoca el procedimiento almacenado pcseSPIngresoSolicitud serializando el request completo a JSON.
	     * @param request Objeto IngresoSolicitudRequestDto con los datos de la solicitud.
	     * @return IngresoSolicitudResponseDto con el ID generado y el estado de la operación.
	     * @throws PlataformaBaseException Si ocurre un error en la serialización o ejecución del SP.
	     */
 
	
    private static final Logger LOGGER = LoggerFactory.getLogger(IngresoSolicitudRepositoryImpl.class);
 
    private static final String SP_NAME = "pcseSPIngresoSolicitud";
 
    // Parámetros IN
    private static final String P_ID_USUARIO = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";
    private static final String P_JSON = "p_json"; // Aquí enviamos el JSON del contratante
 
    // Parámetros OUT
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";
 
    @PersistenceContext
    private EntityManager em;
 
    // Normalización
    private static final String OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";
    private final ObjectMapper objectMapper;
 
    public IngresoSolicitudRepositoryImpl(final ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
 
 
@Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public IngresoSolicitudResponseDto ingresar(final IngresoSolicitudRequestDto request)
            throws PlataformaBaseException {
        try {
            return callSpWithJson(
                    request.getP_id_usuario(),
                    request.getP_tipo_usuario(),
                    request);
        } catch (PlataformaBaseException e) {
            throw e;
        } catch (Exception e) {
            throw new PlataformaBaseException("Error al procesar la solicitud", e, 500, "SP_INVOCATION_ERR");
        }
    }
 
 
/**
     * Lógica encapsulada para invocar el SP pcseSPIngresoSolicitud.
     * - Serializa el objeto completo del request a JSON.
     * - Registra parámetros IN y OUT en el StoredProcedureQuery.
     * - Ejecuta el SP y construye la respuesta normalizada.
     * @param p_id_usuario Identificador del usuario.
     * @param p_tipo_usuario Tipo de usuario.
     * @param request Objeto completo que se serializa a JSON.
     * @return IngresoSolicitudResponseDto con datos del SP.
     * @throws PlataformaBaseException Si ocurre un error en la ejecución.
     */
 
 
    private IngresoSolicitudResponseDto callSpWithJson(
            final String p_id_usuario,
            final String p_tipo_usuario,
            final IngresoSolicitudRequestDto request) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) LOGGER.info("Invocando {}", SP_NAME);
            if (LOGGER.isDebugEnabled()) LOGGER.debug("{} request(len)={}", SP_NAME, request == null ? 0 : 1);
 
            // Serializamos el request completo (incluye id_rubro, id_tipo_seguro y contratante)
            final String p_json = objectMapper.writeValueAsString(request);
 
            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_JSON, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);
 
            sp.setParameter(P_ID_USUARIO, p_id_usuario);
            sp.setParameter(P_TIPO_USUARIO, p_tipo_usuario);
            sp.setParameter(P_JSON, p_json);
 
            sp.execute();
 
            // Manejo seguro del ID
            final Object idObj = sp.getOutputParameterValue(P_ID_SOLICITUD);
            Long p_id_solicitud = null;
            if (idObj instanceof Number) {
                p_id_solicitud = ((Number) idObj).longValue();
            } else if (idObj != null) {
                p_id_solicitud = parseLongSafe(idObj);
            }
 
            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);
 
            final IngresoSolicitudResponseDto resp = new IngresoSolicitudResponseDto();
            resp.setP_id_solicitud(p_id_solicitud);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);
 
            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }
            return resp;
 
        } catch (Exception ex) {
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_INGRESAR_SOLICITUD_ERR, ex);
        }
    }
 
/**
     * Convierte un objeto a Long de forma segura.
     * @param v Objeto a convertir.
     * @return Valor Long o null si no es convertible.
     */
 
 
    private static Long parseLongSafe(Object v) {
        try {
            if (v == null) return null;
            return Long.parseLong(v.toString());
        } catch (Exception ignore) {
            return null;
        }
    }

    /**
     * Sanitiza un mensaje para evitar log forging/inyección.
     * @param m Mensaje a sanitizar.
     * @return Mensaje sanitizado, limitado a 300 caracteres.
     */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}