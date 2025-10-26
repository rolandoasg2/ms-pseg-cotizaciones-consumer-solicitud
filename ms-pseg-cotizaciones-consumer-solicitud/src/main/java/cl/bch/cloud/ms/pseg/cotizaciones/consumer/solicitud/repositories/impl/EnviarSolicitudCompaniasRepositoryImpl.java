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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EnviarSolicitudCompaniasRepository;

@Repository
public class EnviarSolicitudCompaniasRepositoryImpl implements EnviarSolicitudCompaniasRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnviarSolicitudCompaniasRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPEnviarSolicitudCompanias";

    // IN
    private static final String P_ID_SOLICITUD  = "p_id_solicitud";
    private static final String P_ID_USUARIO    = "p_id_usuario";
    private static final String P_TIPO_USUARIO  = "p_tipo_usuario";
    // OUT
    private static final String P_CURSOR            = "p_cursor";          // REF_CURSOR (ignorado por ahora)
    private static final String VC_ESTADO           = "vcEstado";
    private static final String VC_ESTADO_CREACION  = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public EnviarSolicitudCompaniasResponseDto ejecutar(final Long p_id_solicitud,
                                                        final String p_id_usuario,
                                                        final String p_tipo_usuario) {
        try {
            LOGGER.info("Invocando {}", SP_NAME);

            // ===== DEBUG IN: valores que enviaremos al SP =====
            logInParams(p_id_solicitud, p_id_usuario, p_tipo_usuario);

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(P_CURSOR,            void.class,   ParameterMode.REF_CURSOR) // ← NO leer por ahora
                    .registerStoredProcedureParameter(VC_ESTADO,          String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.setParameter(P_ID_USUARIO,   p_id_usuario);
            sp.setParameter(P_TIPO_USUARIO, p_tipo_usuario);

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            // ===== DEBUG OUT: valores devueltos por el SP =====
            logOutParams(vcEstado, vcDetalle);

            final EnviarSolicitudCompaniasResponseDto resp = new EnviarSolicitudCompaniasResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }
            // p_cursor sigue oculto por @JsonIgnore
            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_ENVIAR_SOL_COMPANIAS_ERR");
        }
    }

    /* ================= helpers ================= */

    private static void logInParams(Long idSolicitud, String idUsuario, String tipoUsuario) {
        // Logs (se ven en la bitácora)
        Logger l = LOGGER;
        l.info("[SP CALL] {} IN -> {}={}, {}='{}', {}='{}'",
                SP_NAME,
                P_ID_SOLICITUD, idSolicitud,
                P_ID_USUARIO,   nullToLiteral(idUsuario),
                P_TIPO_USUARIO, nullToLiteral(tipoUsuario));
        //System.out.println("IN  " + P_ID_SOLICITUD + " = " + idSolicitud + " (type=" + typeOf(idSolicitud) + ")");
    }

    private static void logOutParams(String vcEstado, String vcDetalle) {
        LOGGER.info("[SP OUT ] {} OUT -> {}='{}', {}='{}'",
                SP_NAME, VC_ESTADO, nullToLiteral(vcEstado), VC_ESTADO_CREACION, nullToLiteral(vcDetalle));

        System.out.println("========== [SP OUT DEBUG] ==========");
        System.out.println("OUT " + VC_ESTADO          + " = '" + vcEstado  + "'");
        System.out.println("OUT " + VC_ESTADO_CREACION + " = '" + vcDetalle + "'");
        System.out.println("(El cursor '" + P_CURSOR + "' no se lee ni se serializa por ahora)");
        System.out.println("====================================");
    }

    private static String nullToLiteral(String v) {
        return v == null ? "null" : v;
    }

    private static String typeOf(Object v) {
        return (v == null) ? "null" : v.getClass().getSimpleName();
    }
}
