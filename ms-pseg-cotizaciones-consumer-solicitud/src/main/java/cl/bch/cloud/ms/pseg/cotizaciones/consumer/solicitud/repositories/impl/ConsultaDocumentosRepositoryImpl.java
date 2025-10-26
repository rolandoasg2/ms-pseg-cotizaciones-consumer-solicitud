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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ConsultaDocumentosRepository;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPConsultaDocumentos
 */
@Repository
public class ConsultaDocumentosRepositoryImpl implements ConsultaDocumentosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultaDocumentosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPConsultaDocumentos";

    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ConsultaDocumentosResponseDto consultar(final Long p_id_solicitud) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}", SP_NAME, P_ID_SOLICITUD, maskId(p_id_solicitud));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);

            sp.execute();

            // REF CURSOR → List<Object[]>, mapeo por índice (idéntico al SELECT del SP)
            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ConsultaDocumentosItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] r : rows) {
                    final ConsultaDocumentosItemDto it = new ConsultaDocumentosItemDto();
                    // Orden según SELECT del SP:
                    // 0:id_documento_adjunto (VARCHAR2) 1:corr_documento (NUMBER)
                    // 2:documento_principal (CHAR(1)) 3:ruta_origen 4:ruta_destino
                    // 5:fecha_creacion (DATE) 6:usuario_creacion 7:fecha_modificacion (DATE) 8:usuario_modificacion
                    it.setId_documento_adjunto(toStr(r, 0));
                    it.setCorr_documento(toLong(r, 1));
                    it.setDocumento_principal(toStr(r, 2));
                    it.setRuta_documento_origen(toStr(r, 3));
                    it.setRuta_documento_destino(toStr(r, 4));
                    it.setFecha_creacion(toOdt(r, 5));        // DATE -> OffsetDateTime
                    it.setUsuario_creacion(toStr(r, 6));
                    it.setFecha_modificacion(toOdt(r, 7));    // DATE -> OffsetDateTime
                    it.setUsuario_modificacion(toStr(r, 8));
                    items.add(it);
                }
            }

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ConsultaDocumentosResponseDto resp = new ConsultaDocumentosResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);
            resp.setP_cursor(items);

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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_CONSULTA_DOCUMENTOS_ERR");
        }
    }

    // ===== Helpers =====
    private static Long toLong(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return (r[i] instanceof Number) ? ((Number) r[i]).longValue() : parseLongSafe(r[i].toString());
    }
    private static String toStr(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }
    private static Long parseLongSafe(String s) {
        try { return (s == null || s.isBlank()) ? null : Long.parseLong(s); } catch (Exception e) { return null; }
    }
    /** Convierte DATE/TIMESTAMP -> OffsetDateTime (UTC). Si viene null o String no parseable, retorna null. */
    private static OffsetDateTime toOdt(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;

        if (v instanceof Timestamp) {
            return ((Timestamp) v).toInstant().atOffset(ZoneOffset.UTC);
        }
        if (v instanceof java.util.Date) {
            return new Timestamp(((java.util.Date) v).getTime()).toInstant().atOffset(ZoneOffset.UTC);
        }
        if (v instanceof OffsetDateTime) {
            return (OffsetDateTime) v;
        }
        if (v instanceof CharSequence) {
            try { return OffsetDateTime.parse(v.toString().trim()); } catch (Exception ignore) {}
        }
        return null;
    }
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length()-4));
    }
}
