// src/main/java/com/plataformasemi/cotizaciones/repository/impl/EliminaAseguradoRepositoryImpl.java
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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminaAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminaAseguradoRepository;

/**
 * =============================================================================
 * RepositoryImpl: EliminaAseguradoRepositoryImpl
 * SP            : pcseSPEliminaAsegurado
 * Parametría    :
 *   IN  p_id_solicitud     NUMBER
 *   IN  p_rut_asegurado    VARCHAR2
 *   OUT vcEstado           VARCHAR2
 *   OUT vcEstadoCreacion   VARCHAR2
 * Notas         :
 *  - Normalización mínima (código/mensaje) en el repo: OK→200/OK, else→400/detalle.
 *  - Manejo de errores lanzando PlataformaBaseException con httpCode y internalCode.
 *  - Estilo alineado al ejemplo EliminarBeneficiarioRepositoryImpl.
 * =============================================================================
 */
@Repository
public class EliminaAseguradoRepositoryImpl implements EliminaAseguradoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminaAseguradoRepositoryImpl.class);

    // SP y parámetros
    private static final String SP_NAME            = "pcseSPEliminaAsegurado";
    private static final String P_ID_SOLICITUD     = "p_id_solicitud";
    private static final String P_RUT_ASEGURADO    = "p_rut_asegurado";
    private static final String VC_ESTADO          = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public EliminaAseguradoResponseDto eliminar(final Long p_id_solicitud,
                                                final String p_rut_asegurado)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) LOGGER.info("Invocando {}", SP_NAME);
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(p_id_solicitud),
                        P_RUT_ASEGURADO, maskRut(p_rut_asegurado));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUT_ASEGURADO, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.setParameter(P_RUT_ASEGURADO, trimOrNull(p_rut_asegurado));

            sp.execute();

            // === Estados del SP
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            // === Armar respuesta
            final EliminaAseguradoResponseDto resp = new EliminaAseguradoResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // === Normalización mínima (código/mensaje) en el repo (igual estilo que el ejemplo)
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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_ELIMINA_ASEGURADO_ERR");
        }
 
        
        
        
        
    }

    // ================== HELPERS ==================
    private static String trimOrNull(String s) {
        if (s == null) return null;
        final String t = s.trim();
        return t.isEmpty() ? null : t;
    }
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String safe(String v) { return v == null ? null : v.replace("\r","").replace("\n",""); }
    private static String maskId(Long id) {
        if (id == null) return "null";
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String maskRut(String rut) {
        if (rut == null || rut.isEmpty()) return "null";
        final String s = rut.trim();
        if (s.length() <= 3) return "***";
        return s.substring(0, 2) + "***" + s.substring(s.length() - 1);
    }
}
