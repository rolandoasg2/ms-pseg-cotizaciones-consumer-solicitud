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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarPadreRepository;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPListarPadre
 * - OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * - Mapea por índice según SELECT del SP
 * - Normalización de respuesta aquí (Service no normaliza)
 */
@Repository
public class ListarPadreRepositoryImpl implements ListarPadreRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarPadreRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarPadre";

    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // Normalización estándar
    // PMD FIX: AvoidLiteralsInIfCondition – usar constante
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    // PMD FIX: AvoidMagicNumbers – usar constantes para códigos HTTP
    private static final int HTTP_OK = 200;
    private static final int HTTP_BAD_REQUEST = 400;

    // PMD FIX: AvoidMagicNumbers – índices del REF CURSOR
    private static final int IDX_ID_LISTAPADRE = 0;
    private static final int IDX_DESC_LISTAPADRE = 1;
    private static final int IDX_FECHA_CREACION = 2;
    private static final int IDX_USUARIO_CREACION = 3;
    private static final int IDX_FECHA_MODIFICACION = 4;
    private static final int IDX_USUARIO_MODIFICACION = 5;

    // PMD FIX: AvoidMagicNumbers – longitud máxima de mensaje en logs
    private static final int LOG_MSG_MAX = 300;

    @PersistenceContext
    private EntityManager em;

    /** Constructor requerido por el contenedor/proxy (PMD: AtLeastOneConstructor). */
    public ListarPadreRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarPadreResponseDto listar() throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.execute();

            // === REF CURSOR -> filas ===
            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ListarPadreItemDto> items = new ArrayList<>();

            if (rows != null) {
                for (Object[] row : rows) {
                    final ListarPadreItemDto item = ListarPadreItemDto.builder()
                            .id_listapadre(toStr(row, IDX_ID_LISTAPADRE))     // NUEVO mapeo
                            .descripcion_listapadre(toStr(row, IDX_DESC_LISTAPADRE))
                            .fecha_creacion(toOdt(row, IDX_FECHA_CREACION))
                            .usuario_creacion(toStr(row, IDX_USUARIO_CREACION))
                            .fecha_modificacion(toOdt(row, IDX_FECHA_MODIFICACION))
                            .usuario_modificacion(toStr(row, IDX_USUARIO_MODIFICACION))
                            .build();
                    items.add(item);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarPadreResponseDto resp = new ListarPadreResponseDto();
            resp.setP_cursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // PMD FIX: AvoidLiteralsInIfCondition – usamos constante
            if (ESTADO_OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(HTTP_OK);
                resp.setMensaje(ESTADO_OK);
            } else {
                resp.setCodigo(HTTP_BAD_REQUEST);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTA_PADRE_ERR, ex);
        }
    }

    // ===== Helpers =====
    private static String toStr(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }

    private static OffsetDateTime toOdt(final Object[] r, final int i) {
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
            try {
                return OffsetDateTime.parse(v.toString().trim());
            } catch (Exception ignore) {
                // PMD: SwallowedException intencional para fallback -> null
            }
        }
        return null;
    }

    // PMD: utilidad para logs seguros (limita longitud y normaliza whitespaces)
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
        // ^ PMD FIX: AvoidMagicNumbers – usa LOG_MSG_MAX
    }
}
