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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ObtenerMinimoCotizacionesRepository;

import java.math.BigDecimal;

/**
 * RepositoryImpl: invoca pcseSPObtenerMinimoCotizaciones.
 * IN : p_id_solicitud (NUMBER)
 * OUT: p_minimo_cotizaciones (NUMBER), vcEstado, vcEstadoCreacion
 * Normaliza la respuesta (código y mensaje) según vcEstado.
 */
@Repository
public class ObtenerMinimoCotizacionesRepositoryImpl implements ObtenerMinimoCotizacionesRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ObtenerMinimoCotizacionesRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPObtenerMinimoCotizaciones";

    // IN
    private static final String P_ID_SOLICITUD        = "p_id_solicitud";
    // OUT
    private static final String P_MINIMO_COTIZACIONES = "p_minimo_cotizaciones";
    private static final String VC_ESTADO             = "vcEstado";
    private static final String VC_ESTADO_CREACION    = "vcEstadoCreacion";

    // Normalización estándar
    private static final String OK     = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ObtenerMinimoCotizacionesResponseDto obtenerMinimo(final Long p_id_solicitud)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}", SP_NAME, P_ID_SOLICITUD, maskId(p_id_solicitud));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD,        Long.class,      ParameterMode.IN)
                    // CAMBIO: usar BigDecimal.class para NUMBER OUT
                    .registerStoredProcedureParameter(P_MINIMO_COTIZACIONES, BigDecimal.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO,             String.class,    ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION,    String.class,    ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.execute();

            // Lectura como BigDecimal y conversión a Long
            final BigDecimal outMinBD = (BigDecimal) sp.getOutputParameterValue(P_MINIMO_COTIZACIONES);
            final Long minimo          = (outMinBD != null) ? outMinBD.longValue() : null;

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ObtenerMinimoCotizacionesResponseDto resp = new ObtenerMinimoCotizacionesResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);
            resp.setMinimoCotizaciones(minimo);

            // Normalización BCH
            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }

            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} OUT {}={} {}={} {}={}",
                        SP_NAME,
                        P_MINIMO_COTIZACIONES, minimo,
                        VC_ESTADO, vcEstado,
                        VC_ESTADO_CREACION, safeMsg(vcDetalle));
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()));
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_OBTENER_MINIMO_COTIZACIONES_ERR, ex);
        }
    }

    /* ================= Helpers ================= */
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
