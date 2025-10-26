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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarBeneficiarioRepository;

/**
 * =============================================================================
 * RepositoryImpl: ModificarBeneficiarioRepositoryImpl
 * SP            : pcseSPModificaBeneficiario
 * Parametría    (1:1 con el SP)
 * =============================================================================
 */
@Repository
public class ModificarBeneficiarioRepositoryImpl implements ModificarBeneficiarioRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarBeneficiarioRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPModificaBeneficiario";

    // IN
    private static final String P_ID_SOL    = "p_id_solicitud";
    private static final String P_RUT_BEN   = "p_rut_beneficiario";
    private static final String P_NOM_RSOC  = "p_nombre_razon_social_beneficiario";
    private static final String P_MAIL      = "p_mail_beneficiario";
    private static final String P_FONO      = "p_telefono_beneficiario";
    private static final String P_REGION    = "p_region_beneficiario";
    private static final String P_CIUDAD    = "p_ciudad_beneficiario";
    private static final String P_COMUNA    = "p_comuna_beneficiario";
    private static final String P_DIR       = "p_direccion_beneficiario";
    private static final String P_NUM_DIR   = "p_numero_dir_beneficiario";
    private static final String P_DEPTO     = "p_departamento_block_beneficiario";
    private static final String P_CASA      = "p_casa_beneficiario";
    private static final String P_USR_MOD   = "p_usuario_modificacion";

    // OUT
    private static final String VC_ESTADO   = "vcEstado";
    private static final String VC_DETALLE  = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ModificarBeneficiarioResponseDto ejecutar(
            final Long   p_id_solicitud,
            final String p_rut_beneficiario,
            final String p_nombre_razon_social_beneficiario,
            final String p_mail_beneficiario,
            final String p_telefono_beneficiario,
            final String p_region_beneficiario,
            final String p_ciudad_beneficiario,
            final String p_comuna_beneficiario,
            final String p_direccion_beneficiario,
            final String p_numero_dir_beneficiario,
            final String p_departamento_block_beneficiario,
            final String p_casa_beneficiario,
            final String p_usuario_modificacion
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL, maskId(p_id_solicitud),
                        P_RUT_BEN, maskRut(p_rut_beneficiario),
                        P_USR_MOD, maskText(p_usuario_modificacion));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOL,  Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUT_BEN, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_NOM_RSOC, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_MAIL, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FONO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_REGION, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CIUDAD, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_COMUNA, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DIR, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_NUM_DIR, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DEPTO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CASA, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_USR_MOD, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,  String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_DETALLE, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOL,   p_id_solicitud);
            sp.setParameter(P_RUT_BEN,  trimOrNull(p_rut_beneficiario));
            sp.setParameter(P_NOM_RSOC, trimOrNull(p_nombre_razon_social_beneficiario));
            sp.setParameter(P_MAIL,     trimOrNull(p_mail_beneficiario));
            sp.setParameter(P_FONO,     trimOrNull(p_telefono_beneficiario));
            sp.setParameter(P_REGION,   trimOrNull(p_region_beneficiario));
            sp.setParameter(P_CIUDAD,   trimOrNull(p_ciudad_beneficiario));
            sp.setParameter(P_COMUNA,   trimOrNull(p_comuna_beneficiario));
            sp.setParameter(P_DIR,      trimOrNull(p_direccion_beneficiario));
            sp.setParameter(P_NUM_DIR,  trimOrNull(p_numero_dir_beneficiario));
            sp.setParameter(P_DEPTO,    trimOrNull(p_departamento_block_beneficiario));
            sp.setParameter(P_CASA,     trimOrNull(p_casa_beneficiario));
            sp.setParameter(P_USR_MOD,  trimOrNull(p_usuario_modificacion));

            sp.execute();

            final String estado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String detalle = (String) sp.getOutputParameterValue(VC_DETALLE);

            final ModificarBeneficiarioResponseDto resp = new ModificarBeneficiarioResponseDto();
            resp.setVcEstado(estado);
            resp.setVcEstadoCreacion(detalle);

            if ("OK".equalsIgnoreCase(estado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje(!isBlank(detalle) ? detalle : "ERROR EN SP");
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME,
                    ex, 500, "SP_MODIFICA_BENEFICIARIO_ERR");
        }
    }

    // Helpers
    private static String trimOrNull(String s) { if (s == null) return null; String t = s.trim(); return t.isEmpty() ? null : t; }
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String maskId(Long id) { if (id == null) return "null"; String s = id.toString(); return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4)); }
    private static String maskRut(String rut) { if (rut == null || rut.isEmpty()) return "null"; String s = rut.trim(); if (s.length() <= 3) return "***"; return s.substring(0, 2) + "***" + s.substring(s.length() - 1); }
    private static String maskText(String v) { if (v == null || v.isEmpty()) return "null"; return (v.length() <= 3) ? "***" : (v.substring(0, 1) + "***"); }
}
