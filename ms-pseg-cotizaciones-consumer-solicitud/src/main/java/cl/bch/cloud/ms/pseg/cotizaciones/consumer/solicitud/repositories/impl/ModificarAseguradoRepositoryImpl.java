// src/main/java/com/plataformasemi/cotizaciones/repository/impl/ModificarAseguradoRepositoryImpl.java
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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarAseguradoRepository;

/**
 * RepositoryImpl: pcseSPModificaAsegurado
 * Parametría 1:1 con el SP.
 * Normalización mínima (código/mensaje): OK→200/OK, else→400/detalle.
 */
@Repository
public class ModificarAseguradoRepositoryImpl implements ModificarAseguradoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarAseguradoRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPModificaAsegurado";

    // IN
    private static final String P_ID_SOL   = "p_id_solicitud";
    private static final String P_RUT      = "p_rut_asegurado";
    private static final String P_NOM_RSOC = "p_nombre_razon_social_asegurado";
    private static final String P_MAIL     = "p_mail_asegurado";
    private static final String P_FONO     = "p_telefono_asegurado";
    private static final String P_REGION   = "p_region_asegurado";
    private static final String P_CIUDAD   = "p_ciudad_asegurado";
    private static final String P_COMUNA   = "p_comuna_asegurado";
    private static final String P_DIR      = "p_direccion_asegurado";
    private static final String P_NUM_DIR  = "p_numero_dir_asegurado";
    private static final String P_DEPTO    = "p_departamento_block_asegurado";
    private static final String P_CASA     = "p_casa_asegurado";
    private static final String P_USR_MOD  = "p_usuario_modificacion";

    // OUT
    private static final String VC_ESTADO  = "vcEstado";
    private static final String VC_DETALLE = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ModificarAseguradoResponseDto ejecutar(
            final Long   p_id_solicitud,
            final String p_rut_asegurado,
            final String p_nombre_razon_social_asegurado,
            final String p_mail_asegurado,
            final String p_telefono_asegurado,
            final String p_region_asegurado,
            final String p_ciudad_asegurado,
            final String p_comuna_asegurado,
            final String p_direccion_asegurado,
            final String p_numero_dir_asegurado,
            final String p_departamento_block_asegurado,
            final String p_casa_asegurado,
            final String p_usuario_modificacion
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) LOGGER.info("Invocando {}", SP_NAME);
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL, maskId(p_id_solicitud),
                        P_RUT, maskRut(p_rut_asegurado),
                        P_USR_MOD, maskText(p_usuario_modificacion));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOL,   Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUT,      String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_NOM_RSOC, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_MAIL,     String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FONO,     String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_REGION,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CIUDAD,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_COMUNA,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DIR,      String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_NUM_DIR,  String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DEPTO,    String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CASA,     String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_USR_MOD,  String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,  String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_DETALLE, String.class, ParameterMode.OUT);

            // Set IN
            sp.setParameter(P_ID_SOL,   p_id_solicitud);
            sp.setParameter(P_RUT,      trimOrNull(p_rut_asegurado));
            sp.setParameter(P_NOM_RSOC, trimOrNull(p_nombre_razon_social_asegurado));
            sp.setParameter(P_MAIL,     trimOrNull(p_mail_asegurado));
            sp.setParameter(P_FONO,     trimOrNull(p_telefono_asegurado));
            sp.setParameter(P_REGION,   trimOrNull(p_region_asegurado));
            sp.setParameter(P_CIUDAD,   trimOrNull(p_ciudad_asegurado));
            sp.setParameter(P_COMUNA,   trimOrNull(p_comuna_asegurado));
            sp.setParameter(P_DIR,      trimOrNull(p_direccion_asegurado));
            sp.setParameter(P_NUM_DIR,  trimOrNull(p_numero_dir_asegurado));
            sp.setParameter(P_DEPTO,    trimOrNull(p_departamento_block_asegurado));
            sp.setParameter(P_CASA,     trimOrNull(p_casa_asegurado));
            sp.setParameter(P_USR_MOD,  trimOrNull(p_usuario_modificacion));

            // Ejecutar
            sp.execute();

            // OUT
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_DETALLE);

            final ModificarAseguradoResponseDto resp = new ModificarAseguradoResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización mínima (código/mensaje) en el repo (igual estilo)
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje(!isBlank(vcDetalle) ? vcDetalle : "ERROR EN SP");
            }

            return resp;
            
        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_MODIFICA_ASEGURADO_ERR");
        }

    }

    // ===== Utils =====
    private static String trimOrNull(String v) {
        if (v == null) return null;
        final String t = v.trim();
        return t.isEmpty() ? null : t;
    }
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String safe(String v) { return v == null ? null : v.replace("\r","").replace("\n",""); }
    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return null;
        return v.length() <= 3 ? "***" : (v.substring(0,1) + "***");
    }
    private static String maskRut(String v) {
        if (v == null || v.isEmpty()) return null;
        return v.length() <= 4 ? "***" : ("***" + v.substring(v.length()-4));
    }
    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = String.valueOf(id);
        return s.length() <= 3 ? "***" : ("***" + s.substring(s.length()-3));
    }
}
