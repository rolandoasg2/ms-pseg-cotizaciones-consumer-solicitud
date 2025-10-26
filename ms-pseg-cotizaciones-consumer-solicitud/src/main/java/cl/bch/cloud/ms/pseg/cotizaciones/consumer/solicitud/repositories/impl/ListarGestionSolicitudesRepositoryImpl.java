package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesCompItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesObsItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarGestionSolicitudesRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;
import java.sql.ResultSet;
import java.sql.SQLException; // PMD FIX: excepción específica
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.*; // List, Map, Collections, etc.
import java.util.Date; // PMD FIX: UnnecessaryFullyQualifiedName (usamos Date importado)

/**
 * RepositoryImpl para: pcseSPListarGestionSolicitudes
 * - Mantiene lógica original.
 * - Conversión robusta de fechas (Oracle/Java).
 * - Norma BCH (logs, normalización de estado).
 * - Respeta el ORDEN DEL SP (no ordena en Java).
 */
@Repository
public class ListarGestionSolicitudesRepositoryImpl implements ListarGestionSolicitudesRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarGestionSolicitudesRepositoryImpl.class);
    private static final String SP_NAME = "pcseSPListarGestionSolicitudes";

    // IN
    private static final String P_ID_USUARIO   = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";

    // OUT cursores
    private static final String PS_CURSOR = "ps_cursor";
    private static final String PO_CURSOR = "po_cursor";
    private static final String PB_CURSOR = "pb_cursor";

    // OUT estado SP
    private static final String VC_ESTADO          = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    private static final String OK     = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    // PMD FIX: AvoidLiteralsInIfCondition – usar constantes para nombres de clases Oracle
    private static final String ORACLE_TS_CLASS   = "oracle.sql.TIMESTAMP";
    private static final String ORACLE_DATE_CLASS = "oracle.sql.DATE";

    @PersistenceContext
    private EntityManager em;

    /**
     * Constructor por defecto requerido por el contenedor/proxy.
     * PMD FIX: AtLeastOneConstructor
     */
    public ListarGestionSolicitudesRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarGestionSolicitudesResponseDto ejecutar(final String p_id_usuario, final String p_tipo_usuario)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}, {}={}", SP_NAME,
                        P_ID_USUARIO, maskId(p_id_usuario),
                        P_TIPO_USUARIO, safeStr(p_tipo_usuario));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_USUARIO,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(PS_CURSOR,      void.class,   ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(PO_CURSOR,      void.class,   ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(PB_CURSOR,      void.class,   ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO,      String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_USUARIO,   p_id_usuario);
            sp.setParameter(P_TIPO_USUARIO, p_tipo_usuario);
            sp.execute();

            // PMD FIX: toRows(...) nunca retorna null → evitamos ReturnEmptyCollectionRatherThanNull aguas arriba
            final List<Object[]> rowsPs = toRows(sp.getOutputParameterValue(PS_CURSOR));
            final List<Object[]> rowsPo = toRows(sp.getOutputParameterValue(PO_CURSOR));
            final List<Object[]> rowsPb = toRows(sp.getOutputParameterValue(PB_CURSOR));

            // Map: observaciones por solicitud (respeta orden del SP: insertamos en el orden que llegan)
            final Map<Long, List<ListarGestionSolicitudesObsItemDto>> obsPorSolicitud = new HashMap<>();
            if (!rowsPo.isEmpty()) {
                for (Object[] r : rowsPo) {
                    final Long idSol = toLong(r, 0);
                    if (idSol == null) continue;

                    final ListarGestionSolicitudesObsItemDto d = new ListarGestionSolicitudesObsItemDto();
                    d.setId_solicitud(idSol);
                    d.setFecha_creacion_observacion(toOdt(r, 1));
                    d.setFecha_correccion_observacion(toOdt(r, 2));
                    d.setObservacion(toStr(r, 3));
                    d.setId_coordinador(toStr(r, 4));
                    d.setNombre_coordinador(toStr(r, 5));

                    // ArrayList preserva orden de inserción ⇒ mismo orden del SP
                    obsPorSolicitud.computeIfAbsent(idSol, k -> new ArrayList<>()).add(d);
                }
            }

            // Map: compañías por solicitud (mismo criterio: orden = el del SP)
            final Map<Long, List<ListarGestionSolicitudesCompItemDto>> compPorSolicitud = new HashMap<>();
            if (!rowsPb.isEmpty()) {
                for (Object[] r : rowsPb) {
                    final Long idSol = toLong(r, 0);
                    if (idSol == null) continue;

                    final ListarGestionSolicitudesCompItemDto d = new ListarGestionSolicitudesCompItemDto();
                    d.setId_solicitud(idSol);
                    d.setId_compania_seguro(toLong(r, 1));
                    d.setNombre_compania_seguro(toStr(r, 2));
                    d.setId_estado_cotizacion(toLong(r, 3));
                    d.setNombre_estado_cotizacion(toStr(r, 4));
                    d.setFecha_creacion_cotizacion(toOdt(r, 5));
                    d.setFecha_envio_cotizacion(toOdt(r, 6));
                    d.setFecha_recepcion_cotizacion(toOdt(r, 7));
                    d.setFecha_aprob_recha_cotizacion(toOdt(r, 8));
                    d.setDias_transcurridos(toLong(r, 9));

                    compPorSolicitud.computeIfAbsent(idSol, k -> new ArrayList<>()).add(d);
                }
            }

            // ps_cursor (padre)
            final List<ListarGestionSolicitudesItemDto> items = new ArrayList<>();
            if (!rowsPs.isEmpty()) {
                for (Object[] r : rowsPs) {
                    // Índices según SELECT del SP:
                    // 0:ID_SOL, 1:RUT, 2:NOMBRE_CONTR, 3:RUBRO, 4:NOM_RUBRO, 5:ID_TIPO,
                    // 6:DESC_TIPO, 7:FECHA_CREACION, 8:FECHA_ENVIO_COORD, 9:FECHA_APROB (null),
                    // 10:ID_ESTADO, 11:NOM_ESTADO, 12:SLA
                    if (LOGGER.isDebugEnabled()) {
                        LOGGER.debug("tipos: fcrea={}, fenv={}", classOf(r, 7), classOf(r, 8));
                    }

                    final Long idSol = toLong(r, 0);

                    final ListarGestionSolicitudesItemDto it = new ListarGestionSolicitudesItemDto();
                    it.setId_solicitud(idSol);
                    it.setRut_contratante(toStr(r, 1));
                    it.setNombre_contratante(toStr(r, 2));
                    it.setRubro(toLong(r, 3));
                    it.setNombre_rubro(toStr(r, 4));
                    it.setId_tipo_seguro(toLong(r, 5));
                    it.setDescripcion_tipo_seguro(toStr(r, 6));
                    it.setFecha_creacion(toOdt(r, 7));            // soporta oracle.sql.TIMESTAMP
                    it.setFecha_envio_coordinador(toOdt(r, 8));
                    it.setFecha_aprobacion_solicitud(toOdt(r, 9));
                    it.setId_estado_solicitud(toLong(r, 10));
                    it.setNombre_estado_solicitud(toStr(r, 11));
                    it.setSla(toStr(r, 12));

                    // IMPORTANTE: no ordenamos, sólo insertamos en el orden que entrega el SP
                    it.setPo_cursor(obsPorSolicitud.getOrDefault(idSol, Collections.emptyList()));
                    it.setPb_cursor(compPorSolicitud.getOrDefault(idSol, Collections.emptyList()));

                    items.add(it);
                }
            }

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarGestionSolicitudesResponseDto resp = new ListarGestionSolicitudesResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);
            //resp.setPs_cursor(items); // SOLO ps_cursor en raíz
            resp.setPsCursor(items);

            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTAR_GESTION_SOL_ERR, ex);
        }
    }

    /* ================= Helpers ================= */

    @SuppressWarnings("unchecked")
    private static List<Object[]> toRows(final Object cursorVal) {
        // PMD FIX: ReturnEmptyCollectionRatherThanNull – nunca retornar null
        if (cursorVal == null) {
            return Collections.emptyList();
        }
        if (cursorVal instanceof List<?> list) {
            try {
                // El provider (Hibernate/Oracle) suele respetar el orden del cursor → lo preservamos
                return (List<Object[]>) list;
            } catch (ClassCastException e) {
                // PMD FIX: evitar EmptyCatchBlock, registrar en debug
                LOGGER.debug("toRows(): tipo de lista inesperado: {}", safeMsg(e.getMessage()));
                return Collections.emptyList();
            }
        }

        // Cuando el proveedor entrega un java.sql.ResultSet
        if (cursorVal instanceof ResultSet rs) {
            // PMD FIX: CloseResource – asegurar cierre del cursor
            try (rs) {
                final List<Object[]> rows = new ArrayList<>();
                final int cols = rs.getMetaData().getColumnCount();
                // IMPORTANTE: iteramos en orden natural del cursor
                while (rs.next()) {
                    final Object[] arr = new Object[cols];
                    for (int i = 1; i <= cols; i++) {
                        arr[i - 1] = rs.getObject(i);
                    }
                    rows.add(arr); // orden = orden del SP
                }
                return rows;
            } catch (SQLException e) { // PMD FIX: excepción específica + sin catch vacío
                LOGGER.debug("toRows(): error leyendo cursor: {}", safeMsg(e.getMessage()), e);
                return Collections.emptyList();
            }
        }

        // Tipo no soportado → lista vacía (no null)
        return Collections.emptyList(); // PMD FIX
    }

    private static Long toLong(final Object[] row, final int i) {
        if (row == null || i < 0 || i >= row.length) return null;
        return toLong(row[i]);
    }
    private static Long toLong(final Object v) {
        if (v == null) return null;
        if (v instanceof Number n) return n.longValue();
        try { return Long.parseLong(v.toString().trim()); } catch (Exception e) { return null; }
    }

    private static String toStr(final Object[] row, final int i) {
        if (row == null || i < 0 || i >= row.length) return null;
        return toStr(row[i]);
    }
    private static String toStr(final Object v) {
        if (v == null) return null;
        final String s = v.toString().replaceAll("[\\r\\n\\t]", " ").trim();
        return s.isEmpty() ? null : s;
    }

    /** Convierte cualquier tipo común a OffsetDateTime(UTC) sin usar Date#toInstant(). */
    private static OffsetDateTime toOdt(final Object[] r, final int idx) {
        if (r == null || idx < 0 || idx >= r.length) return null;
        return toOdt(r[idx]);
    }

    private static OffsetDateTime toOdt(final Object v) {
        try {
            if (v == null) return null;

            // java.sql.Timestamp
            if (v instanceof Timestamp ts) {
                return ts.toInstant().atOffset(ZoneOffset.UTC);
            }
            // java.util.Date / java.sql.Date
            if (v instanceof Date d) { // PMD FIX: UnnecessaryFullyQualifiedName
                final Timestamp ts = new Timestamp(d.getTime());
                return ts.toInstant().atOffset(ZoneOffset.UTC);
            }
            // java.time.LocalDateTime
            if (v instanceof LocalDateTime ldt) {
                return ldt.atZone(ZoneId.systemDefault())
                        .toOffsetDateTime()
                        .withOffsetSameInstant(ZoneOffset.UTC);
            }
            // java.time.OffsetDateTime
            if (v instanceof OffsetDateTime odt) {
                return odt.withOffsetSameInstant(ZoneOffset.UTC);
            }
            // PMD FIX: AvoidLiteralsInIfCondition – usar constantes para nombres de clases Oracle
            if (ORACLE_TS_CLASS.equals(v.getClass().getName())) {
                try {
                    final Method m = v.getClass().getMethod("timestampValue");
                    final Object tsObj = m.invoke(v);
                    if (tsObj instanceof Timestamp ts) {
                        return ts.toInstant().atOffset(ZoneOffset.UTC);
                    }
                } catch (Exception e) { // PMD FIX: evitar catch vacío
                    if (LOGGER.isDebugEnabled()) {
                        LOGGER.debug("toOdt(): fallo TIMESTAMP via reflexión: {}", safeMsg(e.getMessage()));
                    }
                }
            }
            if (ORACLE_DATE_CLASS.equals(v.getClass().getName())) {
                try {
                    final Method m = v.getClass().getMethod("dateValue");
                    final Object dObj = m.invoke(v);
                    if (dObj instanceof Date d) {
                        final Timestamp ts = new Timestamp(d.getTime());
                        return ts.toInstant().atOffset(ZoneOffset.UTC);
                    }
                } catch (Exception e) { // PMD FIX: evitar catch vacío
                    if (LOGGER.isDebugEnabled()) {
                        LOGGER.debug("toOdt(): fallo DATE via reflexión: {}", safeMsg(e.getMessage()));
                    }
                }
            }
            // CharSequence ISO
            if (v instanceof CharSequence cs) {
                final String s = cs.toString().trim();
                try {
                    return OffsetDateTime.parse(s);
                } catch (Exception e) { // PMD FIX: evitar catch vacío
                    if (LOGGER.isDebugEnabled()) {
                        LOGGER.debug("toOdt(): parse ISO falló: {}", safeMsg(e.getMessage()));
                    }
                }
            }
            return null;
        } catch (Exception e) { // PMD FIX: evitar EmptyCatchBlock
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("toOdt(): error genérico: {}", safeMsg(e.getMessage()), e);
            }
            return null;
        }
    }

    private static String classOf(final Object[] r, final int idx) {
        if (r == null || idx < 0 || idx >= r.length) return "n/a";
        final Object v = r[idx];
        return (v == null) ? "null" : v.getClass().getName();
    }

    private static String maskId(final String s) {
        if (s == null) return null;
        final int n = s.length();
        return n <= 4 ? "***" : ("***" + s.substring(n - 4));
    }

    private static String safeStr(final String s) { return (s == null) ? "null" : s; }

    /**
     * Sanitiza un mensaje para evitar log forging/inyección.
     * @param m Mensaje a sanitizar.
     * @return Mensaje sanitizado, limitado a 300 caracteres.
     */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
