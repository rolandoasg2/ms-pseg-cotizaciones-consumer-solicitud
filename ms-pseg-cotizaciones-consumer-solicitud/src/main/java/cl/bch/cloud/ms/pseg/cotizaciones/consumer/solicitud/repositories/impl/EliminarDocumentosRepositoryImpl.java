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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminarDocumentosRepository;

import java.sql.Timestamp;
import java.time.OffsetDateTime;

/**
 * RepositoryImpl: invoca pcseSPEliminarDocumentos
 * - Normaliza codigo/mensaje según vcEstado (200/OK, 400/ERROR)
 */
@Repository
public class EliminarDocumentosRepositoryImpl implements EliminarDocumentosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarDocumentosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPEliminarDocumentos";

    // IN
    private static final String P_ID_SOL   = "p_id_solicitud";
    private static final String P_CORR_DOC = "p_corr_documento";
    private static final String P_FEC_MOD  = "p_fecha_modificacion";
    private static final String P_USR_MOD  = "p_usuario_modificacion";

    // OUT
    private static final String VC_ESTADO  = "vcEstado";
    private static final String VC_DETALLE = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public EliminarDocumentosResponseDto eliminar(final Long p_id_solicitud,
                                                  final Long p_corr_documento,
                                                  final OffsetDateTime p_fecha_modificacion,
                                                  final String p_usuario_modificacion)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={}",
                        SP_NAME,
                        P_ID_SOL, maskId(p_id_solicitud),
                        P_CORR_DOC, maskId(p_corr_documento),
                        P_USR_MOD, maskUser(p_usuario_modificacion));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOL,   Long.class,      ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CORR_DOC, Long.class,      ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FEC_MOD,  Timestamp.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_USR_MOD,  String.class,    ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,  String.class,    ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_DETALLE, String.class,    ParameterMode.OUT);

            sp.setParameter(P_ID_SOL,   p_id_solicitud);
            sp.setParameter(P_CORR_DOC, p_corr_documento);
            sp.setParameter(P_FEC_MOD,  toTs(p_fecha_modificacion)); // OffsetDateTime → Timestamp
            sp.setParameter(P_USR_MOD,  trimOrNull(p_usuario_modificacion));

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_DETALLE);

            final EliminarDocumentosResponseDto resp = new EliminarDocumentosResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización (estándar)
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safe(ex.getMessage()));
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_ELIMINAR_DOCUMENTOS_ERR");
        }
    }

    // ===== Helpers =====
    private static Timestamp toTs(OffsetDateTime odt) {
        return (odt == null) ? null : Timestamp.from(odt.toInstant());
    }
    private static String trimOrNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }
    private static String safe(String v) {
        return v == null ? null : v.replace("\r", "").replace("\n", "");
    }
    /** Enmascara IDs dejando las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = String.valueOf(id);
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    /** Enmascara usuario dejando primera letra. */
    private static String maskUser(String u) {
        if (u == null || u.isBlank()) return null;
        return u.length() <= 1 ? "*" : (u.charAt(0) + "***");
    }
}
