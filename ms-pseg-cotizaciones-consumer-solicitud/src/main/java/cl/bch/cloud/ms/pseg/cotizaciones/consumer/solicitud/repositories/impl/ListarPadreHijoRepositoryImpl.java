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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarPadreHijoRepository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del repositorio para invocar el procedimiento almacenado pcseSPListarPadreHijo.
 *
 * Entrada:
 *  - id_listapadre (String)
 *
 * Salida (mapea en el response):
 *  - p_cursor (REF CURSOR) con columnas:
 *      [idListahijo, descripcionListahijo, fechaCreacion, usuarioCreacion, fechaModificacion, usuarioModificacion]
 *  - vcEstado, vcEstadoCreacion
 *
 * Normalización:
 *  - 200 si vcEstado=OK, de lo contrario 400 (mensaje = detalle o "ERROR EN SP").
 */
@Repository
public class ListarPadreHijoRepositoryImpl implements ListarPadreHijoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarPadreHijoRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarPadreHijo";

    // IN
    private static final String ID_LISTAPADRE = "id_listapadre";
    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition / AvoidMagicNumbers
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";
    private static final int MASK_TAIL = 4;
    private static final int HTTP_OK = 200;
    private static final int HTTP_BAD_REQUEST = 400;
    private static final int LOG_MSG_MAX = 300;

    // Índices según el SELECT del SP pcseSPListarPadreHijo
    private static final int IDX_ID_LISTAHIJO = 0;
    private static final int IDX_DESCRIPCION_LISTAHIJO = 1;
    private static final int IDX_FECHA_CREACION = 2;
    private static final int IDX_USUARIO_CREACION = 3;
    private static final int IDX_FECHA_MODIFICACION = 4;
    private static final int IDX_USUARIO_MODIFICACION = 5;

    @PersistenceContext
    private EntityManager em;

    /** PMD FIX: AtLeastOneConstructor */
    public ListarPadreHijoRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarPadreHijoResponseDto listar(final String id_listapadre) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}", SP_NAME, ID_LISTAPADRE, maskId(id_listapadre));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                .registerStoredProcedureParameter(ID_LISTAPADRE, String.class, ParameterMode.IN)
                .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(ID_LISTAPADRE, id_listapadre);
            sp.execute();

            @SuppressWarnings("unchecked") // PMD: el provider retorna List<Object[]>
            final List<Object[]> rows = sp.getResultList();

            final List<ListarPadreHijoItemDto> items = new ArrayList<>();
            if (rows != null) { // defensivo
                for (Object[] row : rows) {
                    final ListarPadreHijoItemDto item = ListarPadreHijoItemDto.builder()
                        .idListahijo(toStr(row, IDX_ID_LISTAHIJO))
                        .descripcionListahijo(toStr(row, IDX_DESCRIPCION_LISTAHIJO))
                        .fechaCreacion(toOdt(row, IDX_FECHA_CREACION))
                        .usuarioCreacion(toStr(row, IDX_USUARIO_CREACION))
                        .fechaModificacion(toOdt(row, IDX_FECHA_MODIFICACION))
                        .usuarioModificacion(toStr(row, IDX_USUARIO_MODIFICACION))
                        .build();
                    items.add(item);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarPadreHijoResponseDto resp = new ListarPadreHijoResponseDto();
            resp.setP_cursor(items);           // nunca null
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcEstadoCreacion);

            // PMD FIX: AvoidLiteralsInIfCondition – usar constante
            if (ESTADO_OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(HTTP_OK);
                resp.setMensaje(ESTADO_OK);
            } else {
                resp.setCodigo(HTTP_BAD_REQUEST);
                resp.setMensaje(vcEstadoCreacion != null && !vcEstadoCreacion.isBlank() ? vcEstadoCreacion : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTAR_PADRE_HIJO_ERR, ex);
        }
    }

    /* ================= Helpers ================= */

    private static String toStr(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }

    /** Convierte un valor a OffsetDateTime(UTC) soportando Timestamp, Date, OffsetDateTime, LocalDateTime e ISO-8601. */
    private static OffsetDateTime toOdt(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;

        if (v instanceof Timestamp ts) {
            return ts.toInstant().atOffset(ZoneOffset.UTC);
        }
        if (v instanceof java.util.Date d) {
            return new Timestamp(d.getTime()).toInstant().atOffset(ZoneOffset.UTC);
        }
        if (v instanceof OffsetDateTime odt) {
            return odt;
        }
        if (v instanceof LocalDateTime ldt) {
            return ldt.atOffset(ZoneOffset.UTC);
        }
        if (v instanceof CharSequence cs) {
            final String s = cs.toString().trim();
            try {
                return OffsetDateTime.parse(s);
            } catch (DateTimeParseException e) { // PMD FIX: evitar catch genérico y no dejar vacío
                if (LOGGER.isDebugEnabled()) {
                    LOGGER.debug("toOdt(): no parseable '{}'", s, e);
                }
            }
        }
        return null;
    }

    /** PMD FIX: AvoidMagicNumbers – ocultar parte del id en logs. */
    private static String maskId(final String s) {
        if (s == null) return null;
        return s.length() <= MASK_TAIL ? "***" : ("***" + s.substring(s.length() - MASK_TAIL));
    }

    /** PMD FIX: sanitizar mensajes para evitar log forging/inyección y limitar tamaño. */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
        }
}
