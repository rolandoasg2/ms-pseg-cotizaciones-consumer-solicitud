// repository/impl/EliminarBeneficiarioRepositoryImpl.java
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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminarBeneficiarioRepository;

/**
 * =============================================================================
 * RepositoryImpl: EliminarBeneficiarioRepositoryImpl
 * SP            : pcseSPEliminaBeneficiario
 * Parametría    :
 *   IN  p_id_solicitud       NUMBER
 *   IN  p_rut_beneficiario   VARCHAR2
 *   OUT vcEstado             VARCHAR2
 *   OUT vcEstadoCreacion     VARCHAR2
 * Notas         :
 *  - Estilo y estructura alineados con DetalleSolicitudRepositoryImpl.
 *  - Manejo de errores lanzando PlataformaBaseException con código y key.
 * =============================================================================
 */
@Repository
public class EliminarBeneficiarioRepositoryImpl implements EliminarBeneficiarioRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarBeneficiarioRepositoryImpl.class);

    // SP y parámetros
    private static final String SP_NAME              = "pcseSPEliminaBeneficiario";
    private static final String P_ID_SOLICITUD       = "p_id_solicitud";
    private static final String P_RUT_BENEFICIARIO   = "p_rut_beneficiario";
    private static final String VC_ESTADO            = "vcEstado";
    private static final String VC_ESTADO_CREACION   = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public EliminarBeneficiarioResponseDto ejecutar(final Long p_id_solicitud,
                                                    final String p_rut_beneficiario)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(p_id_solicitud),
                        P_RUT_BENEFICIARIO, maskRut(p_rut_beneficiario));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUT_BENEFICIARIO, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.setParameter(P_RUT_BENEFICIARIO, trimOrNull(p_rut_beneficiario));

            sp.execute();

            // === Estados del SP
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            // === Armar respuesta
            final EliminarBeneficiarioResponseDto resp = new EliminarBeneficiarioResponseDto();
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
            // Key y code alineados al estilo del ejemplo
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME,
                    ex, 500, "SP_ELIMINA_BENEFICIARIO_ERR");
        }
    }

    // ================== HELPERS ==================

    private static String trimOrNull(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private static boolean isBlank(String v) {
        return v == null || v.trim().isEmpty();
    }

    private static String maskId(Long id) {
        if (id == null) return "null";
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String maskRut(String rut) {
        if (rut == null || rut.isEmpty()) return "null";
        String s = rut.trim();
        if (s.length() <= 3) return "***";
        return s.substring(0, 2) + "***" + s.substring(s.length() - 1);
    }
}
