package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.CargarPropuestaFirmadaRepository;

/**
 * Repository que invoca el SP pcseSPCargarPropuestaFirmada vía JPA StoredProcedureQuery.
 * Mantiene la lógica de mapeo actual: si vcEstado == "OK" -> codigo 200/OK, else 400 con detalle.
 */
@Repository
public class CargarPropuestaFirmadaRepositoryImpl implements CargarPropuestaFirmadaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(CargarPropuestaFirmadaRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPCargarPropuestaFirmada";

    // Parámetros IN
    private static final String P_ID_SOLICITUD           = "p_id_solicitud";
    private static final String P_ID_USUARIO             = "p_id_usuario";
    private static final String P_TIPO_USUARIO           = "p_tipo_usuario";
    private static final String P_ID_PROPUESTA_FIRMADA   = "p_id_propuesta_firmada";
    private static final String P_RUTA_PROPUESTA_FIRMADA = "p_ruta_propuesta_firmada";

    // Parámetros OUT
    private static final String VC_ESTADO                = "vcEstado";
    private static final String VC_ESTADO_CREACION       = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    /**
     * Ejecuta el stored procedure y arma la respuesta de negocio.
     * Nota: se mantiene la captura genérica para preservar la semántica actual.
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @SuppressWarnings("PMD.AvoidCatchingGenericException")
    public CargarPropuestaFirmadaResponseDto cargar(final CargarPropuestaFirmadaRequestDto req)
            throws PlataformaBaseException {

        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("[!dt dt.trace_id={},dt.span_id={}] Invocando {}", "", "", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}, {}=***, {}={}, {}={}, {}={}",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(req.getP_id_solicitud()),
                        P_ID_USUARIO,
                        P_TIPO_USUARIO, safe(req.getP_tipo_usuario()),
                        P_ID_PROPUESTA_FIRMADA, safe(req.getP_id_propuesta_firmada()),
                        P_RUTA_PROPUESTA_FIRMADA, safe(req.getP_ruta_propuesta_firmada()));
            }

            final StoredProcedureQuery storedProcedure = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD,           Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO,             String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO,           String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_PROPUESTA_FIRMADA,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_PROPUESTA_FIRMADA, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(VC_ESTADO,                String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION,       String.class, ParameterMode.OUT);

            storedProcedure.setParameter(P_ID_SOLICITUD,           req.getP_id_solicitud());
            storedProcedure.setParameter(P_ID_USUARIO,             req.getP_id_usuario());
            storedProcedure.setParameter(P_TIPO_USUARIO,           req.getP_tipo_usuario());
            storedProcedure.setParameter(P_ID_PROPUESTA_FIRMADA,   req.getP_id_propuesta_firmada());
            storedProcedure.setParameter(P_RUTA_PROPUESTA_FIRMADA, req.getP_ruta_propuesta_firmada());

            storedProcedure.execute();

            final String vcEstado  = (String) storedProcedure.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) storedProcedure.getOutputParameterValue(VC_ESTADO_CREACION);

            final CargarPropuestaFirmadaResponseDto response = new CargarPropuestaFirmadaResponseDto();
            response.setVcEstado(vcEstado);
            response.setVcEstadoCreacion(vcDetalle);

            if ("OK".equalsIgnoreCase(vcEstado)) {
                response.setCodigo(200);
                response.setMensaje("OK");
            } else {
                response.setCodigo(400);
                response.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }

            return response;

        } catch (final Exception ex) { // mantener semántica previa
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage(), ex);
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_CARGAR_PROP_FIRMADA_ERR");
        }
    }

    private static String maskId(final Long id) {
        if (id == null) {
            return null;
        }
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String safe(final String s) {
        return s == null ? "null" : s;
    }
}
