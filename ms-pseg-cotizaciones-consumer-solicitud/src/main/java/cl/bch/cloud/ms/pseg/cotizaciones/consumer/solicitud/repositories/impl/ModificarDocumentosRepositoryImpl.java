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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarDocumentosRepository;

import java.sql.Timestamp;
import java.time.OffsetDateTime;

/**
 * RepositoryImpl: invoca pcseSPModificarDocumentos
 */
@Repository
public class ModificarDocumentosRepositoryImpl implements ModificarDocumentosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarDocumentosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPModificarDocumentos";

    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    private static final String P_CORR_DOC    = "p_corr_documento";
    private static final String P_ID_DOC_ADJ  = "p_id_documento_adjunto";
    private static final String P_DOC_PRINC   = "p_documento_principal";
    private static final String P_RUTA_ORIG   = "p_ruta_documento_origen";
    private static final String P_RUTA_DEST   = "p_ruta_documento_destino";
    private static final String P_FECHA_MOD   = "p_fecha_modificacion";
    private static final String P_USUARIO_MOD = "p_usuario_modificacion";
    // OUT
    private static final String VC_ESTADO     = "vcEstado";
    private static final String VC_ESTADO_CRE = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = false)
    public ModificarDocumentosResponseDto modificar(
            final Long p_id_solicitud,
            final Long p_corr_documento,
            final String p_id_documento_adjunto,
            final String p_documento_principal,
            final String p_ruta_documento_origen,
            final String p_ruta_documento_destino,
            final OffsetDateTime p_fecha_modificacion,
            final String p_usuario_modificacion
    ) throws PlataformaBaseException {

        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}, {}={}, {}={}",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(p_id_solicitud),
                        P_CORR_DOC, maskId(p_corr_documento),
                        P_ID_DOC_ADJ, maskText(p_id_documento_adjunto));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CORR_DOC, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_DOC_ADJ, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DOC_PRINC, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_ORIG, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_DEST, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FECHA_MOD, java.sql.Timestamp.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_USUARIO_MOD, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CRE, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.setParameter(P_CORR_DOC, p_corr_documento);
            sp.setParameter(P_ID_DOC_ADJ, p_id_documento_adjunto);
            sp.setParameter(P_DOC_PRINC, p_documento_principal);
            sp.setParameter(P_RUTA_ORIG, p_ruta_documento_origen);
            sp.setParameter(P_RUTA_DEST, p_ruta_documento_destino);
            sp.setParameter(P_FECHA_MOD, (p_fecha_modificacion == null) ? null : Timestamp.from(p_fecha_modificacion.toInstant()));
            sp.setParameter(P_USUARIO_MOD, p_usuario_modificacion);

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CRE);

            final ModificarDocumentosResponseDto resp = new ModificarDocumentosResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización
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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_MODIFICAR_DOCUMENTOS_ERR");
        }
    }

    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length()-4));
    }
    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return null;
        return v.length() <= 3 ? "***" : (v.substring(0,1) + "***");
    }
}
