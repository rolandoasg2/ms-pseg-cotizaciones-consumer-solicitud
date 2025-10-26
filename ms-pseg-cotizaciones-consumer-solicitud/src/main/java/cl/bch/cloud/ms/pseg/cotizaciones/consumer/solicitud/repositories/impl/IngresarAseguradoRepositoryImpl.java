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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresarAseguradoRepository;

/**
 * RepositoryImpl: invoca pcseSPIngresaAsegurados.
 * IN : p_id_solicitud, p_rut_asegurado, p_nombre_razon_social_asegurado, ...
 * OUT: vcEstado, vcEstadoCreacion
 * Normaliza la respuesta (código y mensaje) según vcEstado.
 */
@Repository
public class IngresarAseguradoRepositoryImpl implements IngresarAseguradoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarAseguradoRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPIngresaAsegurados";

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
    private static final String P_DEP_BLK  = "p_departamento_block_asegurado";
    private static final String P_CASA     = "p_casa_asegurado";
    private static final String P_USR_CRE  = "p_usuario_creacion";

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
    public IngresarAseguradosResponseDto ejecutar(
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
            final String p_usuario_creacion
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL, maskId(p_id_solicitud),
                        P_RUT, maskRut(p_rut_asegurado),
                        P_USR_CRE, safeMsg(p_usuario_creacion));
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
                    .registerStoredProcedureParameter(P_DEP_BLK,  String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CASA,     String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_USR_CRE,  String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,          String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOL,   p_id_solicitud);
            sp.setParameter(P_RUT,      p_rut_asegurado);
            sp.setParameter(P_NOM_RSOC, p_nombre_razon_social_asegurado);
            sp.setParameter(P_MAIL,     p_mail_asegurado);
            sp.setParameter(P_FONO,     p_telefono_asegurado);
            sp.setParameter(P_REGION,   p_region_asegurado);
            sp.setParameter(P_CIUDAD,   p_ciudad_asegurado);
            sp.setParameter(P_COMUNA,   p_comuna_asegurado);
            sp.setParameter(P_DIR,      p_direccion_asegurado);
            sp.setParameter(P_NUM_DIR,  p_numero_dir_asegurado);
            sp.setParameter(P_DEP_BLK,  p_departamento_block_asegurado);
            sp.setParameter(P_CASA,     p_casa_asegurado);
            sp.setParameter(P_USR_CRE,  p_usuario_creacion);

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final IngresarAseguradosResponseDto resp = new IngresarAseguradosResponseDto();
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
                LOGGER.debug("{} OUT {}={} {}={}", SP_NAME, VC_ESTADO, vcEstado, VC_ESTADO_CREACION, safeMsg(vcDetalle));
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()));
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_INGRESAR_ASEGURADO_ERR, ex);
        }
    }

    /* ================= Helpers ================= */
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String maskRut(final String rut) {
        if (rut == null) return null;
        final String s = rut.trim();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
