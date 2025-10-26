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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.AprobarCotizacionRepository;

/**
 * RepositoryImpl: invoca el SP de aprobación de cotización.
 * IN : p_id_solicitud, p_id_compania_seguro, p_id_usuario, p_tipo_usuario
 * OUT: vcEstado, vcEstadoCreacion
 * Normaliza la respuesta (código y mensaje) según vcEstado.
 */
@Repository
public class AprobarCotizacionRepositoryImpl implements AprobarCotizacionRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(AprobarCotizacionRepositoryImpl.class);

    private static final String SP_NAME        = "pcseSPAprobarCotizacion";

    // IN
    private static final String P_ID_SOL       = "p_id_solicitud";
    private static final String P_ID_COMPANIA  = "p_id_compania_seguro";
    private static final String P_ID_USUARIO   = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";

    // OUT
    private static final String VC_ESTADO          = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // Normalización estándar
    private static final String OK     = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = false)
    public AprobarCotizacionResponseDto aprobar(final AprobarCotizacionRequestDto req)
            throws PlataformaBaseException {

        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL,      maskId(req.getP_id_solicitud()),
                        P_ID_COMPANIA, maskId(req.getP_id_compania_seguro()),
                        P_ID_USUARIO,  safe(req.getP_id_usuario()),
                        P_TIPO_USUARIO, safe(req.getP_tipo_usuario()));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOL,       Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COMPANIA,  Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,          String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOL,       req.getP_id_solicitud());
            sp.setParameter(P_ID_COMPANIA,  req.getP_id_compania_seguro());
            sp.setParameter(P_ID_USUARIO,   req.getP_id_usuario());
            sp.setParameter(P_TIPO_USUARIO, req.getP_tipo_usuario());

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final AprobarCotizacionResponseDto resp = new AprobarCotizacionResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización BCH
            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }

            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} OUT {}={} {}={}", SP_NAME, VC_ESTADO, vcEstado, VC_ESTADO_CREACION, safe(vcDetalle));
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safe(ex.getMessage()));
            // Usa el catálogo de errores del dominio (agrega el enum si aún no existe)
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_APROBAR_COTIZACION_ERR, ex);
        }
    }

    /* ================= Helpers ================= */
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String safe(final String v) {
        if (v == null) return null;
        final String t = v.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
