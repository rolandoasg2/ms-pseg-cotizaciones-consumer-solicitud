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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminarCompaniasSolicitudRepository;

/**
 * RepositoryImpl: invoca pcseSPEliminarCompaniasSolicitud.
 * IN : p_id_solicitud, p_id_compania_seguro, p_id_usuario, p_tipo_usuario
 * OUT: vcEstado, vcEstadoCreacion
 * Normaliza la respuesta (código y mensaje) según vcEstado.
 */
@Repository
public class EliminarCompaniasSolicitudRepositoryImpl implements EliminarCompaniasSolicitudRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarCompaniasSolicitudRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPEliminarCompaniasSolicitud";

    // Nombres de parámetros del SP (mantener sincronizados con BD)
    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    private static final String P_ID_COMPANIA  = "p_id_compania_seguro";
    private static final String P_ID_USUARIO   = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";
    // OUT
    private static final String VC_ESTADO      = "vcEstado";
    private static final String VC_DETALLE     = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public EliminarCompaniasSolicitudResponseDto eliminar(
            final Long idSolicitud,
            final Long idCompaniaSeguro,
            final String idUsuario,
            final String tipoUsuario
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(idSolicitud),
                        P_ID_COMPANIA,  maskId(idCompaniaSeguro),
                        P_ID_USUARIO,   maskUser(idUsuario),
                        P_TIPO_USUARIO, maskRole(tipoUsuario));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COMPANIA,  Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(VC_ESTADO,      String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_DETALLE,     String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, idSolicitud);
            sp.setParameter(P_ID_COMPANIA,  idCompaniaSeguro);
            sp.setParameter(P_ID_USUARIO,   trimOrNull(idUsuario));
            sp.setParameter(P_TIPO_USUARIO, trimOrNull(tipoUsuario));

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_DETALLE);

            final EliminarCompaniasSolicitudResponseDto resp = EliminarCompaniasSolicitudResponseDto.builder()
                    .vcEstado(vcEstado)
                    .vcEstadoCreacion(vcDetalle)
                    .build();

            // Normalización de estado (mantener lógica)
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }

            return resp;

        } catch (final Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()));
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_ELIMINAR_COMPANIA_SOL_ERR");
        }
    }

    /* ================= Helpers locales ================= */

    private static String trimOrNull(final String v) {
        if (v == null) return null;
        final String t = v.trim();
        return t.isEmpty() ? null : t;
    }

    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = String.valueOf(id);
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String maskUser(final String u) {
        if (u == null || u.isBlank()) return null;
        return u.length() <= 3 ? "***" : (u.substring(0, 1) + "***");
    }

    private static String maskRole(final String r) {
        if (r == null || r.isBlank()) return null;
        return r.substring(0, 1).toUpperCase() + "*";
    }

    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
