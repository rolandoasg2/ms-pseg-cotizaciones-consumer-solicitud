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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresarDocumentoRepository;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;

/**
 * RepositoryImpl: invoca pcseSPIngresarDocumentos
 * - Registra OUT p_corr_documento (NUEVO)
 * - Normaliza codigo/mensaje aquí (Service no normaliza)
 */
@Repository
public class IngresarDocumentoRepositoryImpl implements IngresarDocumentoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarDocumentoRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPIngresarDocumentos";

    // IN
    private static final String P_ID_SOLICITUD            = "p_id_solicitud";
    private static final String P_ID_DOCUMENTO_ADJUNTO    = "p_id_documento_adjunto";
    private static final String P_DOCUMENTO_PRINCIPAL     = "p_documento_principal";
    private static final String P_RUTA_DOC_ORIGEN         = "p_ruta_documento_origen";
    private static final String P_RUTA_DOC_DESTINO        = "p_ruta_documento_destino";
    private static final String P_FECHA_CREACION          = "p_fecha_creacion";
    private static final String P_USUARIO_CREACION        = "p_usuario_creacion";
    // OUT
    private static final String P_CORR_DOCUMENTO          = "p_corr_documento";   // NUEVO
    private static final String VC_ESTADO                 = "vcEstado";
    private static final String VC_ESTADO_CREACION        = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public IngresarDocumentoResponseDto ingresar(
            final Long p_id_solicitud,
            final String p_id_documento_adjunto,
            final String p_documento_principal,
            final String p_ruta_documento_origen,
            final String p_ruta_documento_destino,
            final String p_fecha_creacion,
            final String p_usuario_creacion
    ) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}, {}=***, {}={}, {}={}, {}={}, {}={}, {}={}",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(p_id_solicitud),
                        P_ID_DOCUMENTO_ADJUNTO,
                        P_DOCUMENTO_PRINCIPAL, safeLen(p_documento_principal),
                        P_RUTA_DOC_ORIGEN, safeLen(p_ruta_documento_origen),
                        P_RUTA_DOC_DESTINO, safeLen(p_ruta_documento_destino),
                        P_FECHA_CREACION, p_fecha_creacion,
                        P_USUARIO_CREACION, safeLen(p_usuario_creacion));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_DOCUMENTO_ADJUNTO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DOCUMENTO_PRINCIPAL, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_DOC_ORIGEN, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_DOC_DESTINO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FECHA_CREACION, Date.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_USUARIO_CREACION, String.class, ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(P_CORR_DOCUMENTO, Long.class, ParameterMode.OUT) // NUEVO
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.setParameter(P_ID_DOCUMENTO_ADJUNTO, p_id_documento_adjunto);
            sp.setParameter(P_DOCUMENTO_PRINCIPAL, p_documento_principal);
            sp.setParameter(P_RUTA_DOC_ORIGEN, p_ruta_documento_origen);
            sp.setParameter(P_RUTA_DOC_DESTINO, p_ruta_documento_destino);
            sp.setParameter(P_FECHA_CREACION, parseIsoToDate(p_fecha_creacion));
            sp.setParameter(P_USUARIO_CREACION, p_usuario_creacion);

            sp.execute();

            final Object corrObj = sp.getOutputParameterValue(P_CORR_DOCUMENTO);
            final Long corr = (corrObj instanceof Number) ? ((Number) corrObj).longValue() : null;

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final IngresarDocumentoResponseDto resp = new IngresarDocumentoResponseDto();
            resp.setP_corr_documento(corr);   // <-- nuevo campo expuesto al front
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización de respuesta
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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_INGRESAR_DOC_ERR");
        }
    }

    // ===== Helpers =====
    private static Date parseIsoToDate(String s) {
        if (s == null || s.isBlank()) return null;
        try {
            // ISO con offset
            OffsetDateTime odt = OffsetDateTime.parse(s.trim());
            return Date.from(odt.toInstant());
        } catch (Exception ex) {
            try {
                // yyyy-MM-dd
                return java.sql.Date.valueOf(s.trim());
            } catch (Exception ex2) {
                return null;
            }
        }
    }
    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String safeLen(String v) {
        return (v == null) ? "null" : ("len=" + v.length());
    }
}
