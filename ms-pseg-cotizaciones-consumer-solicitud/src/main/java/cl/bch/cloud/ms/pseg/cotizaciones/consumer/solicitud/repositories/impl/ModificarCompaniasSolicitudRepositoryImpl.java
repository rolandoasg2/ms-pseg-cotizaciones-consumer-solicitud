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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarCompaniasSolicitudRepository;

@Repository
public class ModificarCompaniasSolicitudRepositoryImpl implements ModificarCompaniasSolicitudRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarCompaniasSolicitudRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPModificarCompaniasSolicitud";

    // IN
    private static final String P_ID_SOL = "p_id_solicitud";
    private static final String P_ID_COMP = "p_id_compania_seguro";
    private static final String P_DETALLE = "p_detalle_solicitud_cotizacion";
    private static final String P_ID_USR = "p_id_usuario";
    private static final String P_TIPO_USR = "p_tipo_usuario";
    // OUT
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ModificarCompaniasSolicitudResponseDto ejecutar(
            Long p_id_solicitud,
            Long p_id_compania_seguro,
            String p_detalle_solicitud_cotizacion,
            String p_id_usuario,
            String p_tipo_usuario
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL, maskId(p_id_solicitud),
                        P_ID_COMP, maskId(p_id_compania_seguro),
                        P_ID_USR, maskText(p_id_usuario));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOL, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COMP, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DETALLE, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USR, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USR, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOL, p_id_solicitud);
            sp.setParameter(P_ID_COMP, p_id_compania_seguro);
            sp.setParameter(P_DETALLE, trimOrNull(p_detalle_solicitud_cotizacion));
            sp.setParameter(P_ID_USR, trimOrNull(p_id_usuario));
            sp.setParameter(P_TIPO_USR, trimOrNull(p_tipo_usuario));

            sp.execute();

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ModificarCompaniasSolicitudResponseDto resp = new ModificarCompaniasSolicitudResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización básica (puedes delegarla al Service si prefieres)
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }
            return resp;
        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_MODIFICAR_COMPANIA_SOL_ERR");
        }

    }

    private static String trimOrNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }
    private static String safe(String v) {
        return v == null ? null : v.replace("\\r", "").replace("\\n", "");
    }
    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return null;
        return v.length() <= 3 ? "***" : (v.substring(0,1) + "***");
    }
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
