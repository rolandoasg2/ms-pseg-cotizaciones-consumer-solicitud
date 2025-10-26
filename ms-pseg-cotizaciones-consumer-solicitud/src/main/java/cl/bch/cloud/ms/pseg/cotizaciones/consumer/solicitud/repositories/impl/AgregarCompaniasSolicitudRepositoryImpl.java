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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.AgregarCompaniasSolicitudRepository;

/**
 * RepositoryImpl: invoca pcseSPAgregarCompaniasSolicitud
 * - OUT: vcEstado, vcEstadoCreacion
 * - Normaliza {codigo, mensaje} aquí.
 */
@Repository
public class AgregarCompaniasSolicitudRepositoryImpl implements AgregarCompaniasSolicitudRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(AgregarCompaniasSolicitudRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPAgregarCompaniasSolicitud";

    // IN
    private static final String P_ID_SOL = "p_id_solicitud";
    private static final String P_ID_COMPANIA = "p_id_compania_seguro";
    private static final String P_DETALLE = "p_detalle_solicitud_cotizacion";
    private static final String P_ID_USUARIO = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";

    // OUT
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition / AvoidMagicNumbers
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";
    private static final int HTTP_OK = 200;
    private static final int HTTP_BAD_REQUEST = 400;
    private static final int LOG_MSG_MAX = 300;
    private static final int MASK_TAIL = 4;

    @PersistenceContext
    private EntityManager em;

    /** Constructor requerido por el contenedor/proxy (PMD: AtLeastOneConstructor). */
    public AgregarCompaniasSolicitudRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public AgregarCompaniasSolicitudResponseDto ejecutar(
            final Long p_id_solicitud,
            final Long p_id_compania_seguro,
            final String p_detalle_solicitud_cotizacion,
            final String p_id_usuario,
            final String p_tipo_usuario
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL, maskId(p_id_solicitud),
                        P_ID_COMPANIA, maskId(p_id_compania_seguro),
                        P_DETALLE, maskText(p_detalle_solicitud_cotizacion),
                        P_ID_USUARIO, maskText(p_id_usuario),
                        P_TIPO_USUARIO, maskText(p_tipo_usuario));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOL, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COMPANIA, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DETALLE, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            // Set IN (sanitizando espacios)
            sp.setParameter(P_ID_SOL, p_id_solicitud);
            sp.setParameter(P_ID_COMPANIA, p_id_compania_seguro);
            sp.setParameter(P_DETALLE, trimOrNull(p_detalle_solicitud_cotizacion));
            sp.setParameter(P_ID_USUARIO, trimOrNull(p_id_usuario));
            sp.setParameter(P_TIPO_USUARIO, trimOrNull(p_tipo_usuario));

            sp.execute();

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final AgregarCompaniasSolicitudResponseDto resp = new AgregarCompaniasSolicitudResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcEstadoCreacion);

            // PMD FIX: AvoidLiteralsInIfCondition – usar constante
            if (ESTADO_OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(HTTP_OK);
                resp.setMensaje(ESTADO_OK);
            } else {
                resp.setCodigo(HTTP_BAD_REQUEST);
                resp.setMensaje((vcEstadoCreacion != null && !vcEstadoCreacion.isBlank()) ? vcEstadoCreacion : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            // PMD: log seguro + nivel ERROR (como el ejemplo)
            LOGGER.error("Error al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            // Mantener el mismo código de error para no romper integraciones
            throw new PlataformaBaseException(MsgErrorEnum.SP_AGREGAR_COMPANIAS_SOLICITUD_ERR, ex);
        }
    }

    // ===== Utils =====
    private static String trimOrNull(final String v) {
        if (v == null) return null;
        final String t = v.trim();
        return t.isEmpty() ? null : t;
    }

    // PMD: utilidad para logs seguros (normaliza whitespaces y limita longitud)
    private static String safeMsg(final String v) {
        if (v == null) return "N/A";
        final String t = v.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
    }

    private static String maskText(final String v) {
        if (v == null || v.isEmpty()) return null;
        return v.length() <= 3 ? "***" : (v.substring(0, 1) + "***");
    }

    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = String.valueOf(id);
        return s.length() <= MASK_TAIL ? "***" : ("***" + s.substring(s.length() - MASK_TAIL));
    }
}
