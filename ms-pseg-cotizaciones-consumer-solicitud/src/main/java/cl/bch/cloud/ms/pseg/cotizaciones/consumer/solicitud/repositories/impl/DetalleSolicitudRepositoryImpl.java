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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudAseguradoDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudBeneficiarioDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudObservacionDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.DetalleSolicitudRepository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections; // PMD FIX: ReturnEmptyCollectionRatherThanNull
import java.util.List;

/**
 * RepositoryImpl: pcseSPDetalleSolicitud
 * - Agregados OUT nuevos: p_nombre_estado, p_id_ejecutivo_banco, p_nombre_ejecutivo_banco.
 * - c_observaciones incluye nombre_coordinador e id_coordinador (String).
 * - Lógica original preservada.
 */
@Repository
public class DetalleSolicitudRepositoryImpl implements DetalleSolicitudRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(DetalleSolicitudRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPDetalleSolicitud";

    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";

    // OUT escalares
    private static final String P_RUT_CONTRATANTE = "p_rut_contratante";
    private static final String P_NOMBRE_RAZON_SOCIAL_CONTRATANTE = "p_nombre_razon_social_contratante";
    private static final String P_ID_RUBRO = "p_id_rubro";
    private static final String P_NOMBRE_RUBRO = "p_nombre_rubro";
    private static final String P_ID_TIPO_SEGURO = "p_id_tipo_seguro";
    private static final String P_NOMBRE_TIPO_SEGURO = "p_nombre_tipo_seguro";
    private static final String P_FECHA_CREACION_SOLICITUD = "p_fecha_creacion_solicitud";
    private static final String P_ID_ESTADO_SOLICITUD = "p_id_estado_solicitud";
    private static final String P_NOMBRE_ESTADO = "p_nombre_estado";                    // NUEVO
    private static final String P_SLA = "p_sla";
    private static final String P_ID_EJECUTIVO_BANCO = "p_id_ejecutivo_banco";          // NUEVO
    private static final String P_NOMBRE_EJECUTIVO_BANCO = "p_nombre_ejecutivo_banco";  // NUEVO

    // OUT cursores
    private static final String C_ASEGURADOS = "c_asegurados";
    private static final String C_BENEFICIARIOS = "c_beneficiarios";
    private static final String C_OBSERVACIONES = "c_observaciones";

    // OUT estado SP
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition / AvoidMagicNumbers
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";
    private static final int MASK_TAIL = 4;
    private static final int LOG_MSG_MAX = 300;

    @PersistenceContext
    private EntityManager em;

    /** PMD FIX: AtLeastOneConstructor */
    public DetalleSolicitudRepositoryImpl() {
        // Intencionalmente vacío
    }

    // Patrones de respaldo para parsear strings de Oracle con/ sin milisegundos
    private static final DateTimeFormatter[] ORA_TS_PATTERNS = new DateTimeFormatter[] {
        DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss.SSSSSSSSS"),
        DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss.SSSSSS"),
        DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSSSS"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"),
        DateTimeFormatter.ISO_LOCAL_DATE_TIME
    };

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public DetalleSolicitudResponseDto detallar(final Long p_id_solicitud) throws PlataformaBaseException {
        try {
            if (p_id_solicitud == null) {
                throw new IllegalArgumentException("p_id_solicitud requerido");
            }

            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {} p_id_solicitud=***{}", SP_NAME, maskId(p_id_solicitud));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                // IN
                .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)

                // OUT escalares
                .registerStoredProcedureParameter(P_RUT_CONTRATANTE, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_NOMBRE_RAZON_SOCIAL_CONTRATANTE, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_ID_RUBRO, Long.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_NOMBRE_RUBRO, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_ID_TIPO_SEGURO, Long.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_NOMBRE_TIPO_SEGURO, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_FECHA_CREACION_SOLICITUD, Timestamp.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_ID_ESTADO_SOLICITUD, Long.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_NOMBRE_ESTADO, String.class, ParameterMode.OUT)             // NUEVO
                .registerStoredProcedureParameter(P_SLA, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(P_ID_EJECUTIVO_BANCO, String.class, ParameterMode.OUT)       // NUEVO
                .registerStoredProcedureParameter(P_NOMBRE_EJECUTIVO_BANCO, String.class, ParameterMode.OUT)   // NUEVO

                // OUT cursores
                .registerStoredProcedureParameter(C_ASEGURADOS, void.class, ParameterMode.REF_CURSOR)
                .registerStoredProcedureParameter(C_BENEFICIARIOS, void.class, ParameterMode.REF_CURSOR)
                .registerStoredProcedureParameter(C_OBSERVACIONES, void.class, ParameterMode.REF_CURSOR)

                // OUT estados
                .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.execute();

            final DetalleSolicitudResponseDto resp = new DetalleSolicitudResponseDto();

            // === OUT escalares ===
            resp.setP_rut_contratante((String) sp.getOutputParameterValue(P_RUT_CONTRATANTE));
            resp.setP_nombre_razon_social_contratante((String) sp.getOutputParameterValue(P_NOMBRE_RAZON_SOCIAL_CONTRATANTE));
            resp.setP_id_rubro(toLong(sp.getOutputParameterValue(P_ID_RUBRO)));
            resp.setP_nombre_rubro((String) sp.getOutputParameterValue(P_NOMBRE_RUBRO));
            resp.setP_id_tipo_seguro(toLong(sp.getOutputParameterValue(P_ID_TIPO_SEGURO)));
            resp.setP_nombre_tipo_seguro((String) sp.getOutputParameterValue(P_NOMBRE_TIPO_SEGURO));
            resp.setP_fecha_creacion_solicitud(toOdt(sp.getOutputParameterValue(P_FECHA_CREACION_SOLICITUD)));
            resp.setP_id_estado_solicitud(toLong(sp.getOutputParameterValue(P_ID_ESTADO_SOLICITUD)));
            resp.setP_nombre_estado((String) sp.getOutputParameterValue(P_NOMBRE_ESTADO));                   // NUEVO
            resp.setP_sla((String) sp.getOutputParameterValue(P_SLA));
            resp.setP_id_ejecutivo_banco((String) sp.getOutputParameterValue(P_ID_EJECUTIVO_BANCO));         // NUEVO
            resp.setP_nombre_ejecutivo_banco((String) sp.getOutputParameterValue(P_NOMBRE_EJECUTIVO_BANCO)); // NUEVO

            // === Cursores ===
            final List<Object[]> rsAseg = toRows(sp.getOutputParameterValue(C_ASEGURADOS));
            final List<Object[]> rsBenf = toRows(sp.getOutputParameterValue(C_BENEFICIARIOS));
            final List<Object[]> rsObs  = toRows(sp.getOutputParameterValue(C_OBSERVACIONES));

            resp.setC_asegurados(mapAsegurados(rsAseg));
            resp.setC_beneficiarios(mapBeneficiarios(rsBenf));
            resp.setC_observaciones(mapObservaciones(rsObs));

            // === Estados del SP ===
            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // PMD FIX: AvoidLiteralsInIfCondition – usar constante
            if (ESTADO_OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(ESTADO_OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_DETALLE_SOLICITUD_ERR, ex);
        }
    }

    // ====== Mapeos ======
    private static List<DetalleSolicitudAseguradoDto> mapAsegurados(final List<Object[]> rows) {
        final List<DetalleSolicitudAseguradoDto> out = new ArrayList<>();
        if (rows == null || rows.isEmpty()) return out; // defensivo
        for (Object[] r : rows) {
            // Orden según SELECT c_asegurados del SP
            DetalleSolicitudAseguradoDto d = new DetalleSolicitudAseguradoDto();
            d.setRut_asegurado(toStr(r, 0));
            d.setNombre_razon_social_asegurado(toStr(r, 1));
            d.setMail_asegurado(toStr(r, 2));
            d.setTelefono_asegurado(toStr(r, 3));
            d.setRegion_asegurado(toStr(r, 4));
            d.setCiudad_asegurado(toStr(r, 5));
            d.setComuna_asegurado(toStr(r, 6));
            d.setDireccion_asegurado(toStr(r, 7));
            d.setNumero_dir_asegurado(toStr(r, 8));
            d.setDepartamento_block_asegurado(toStr(r, 9));
            d.setCasa_asegurado(toStr(r, 10));
            out.add(d);
        }
        return out;
    }

    private static List<DetalleSolicitudBeneficiarioDto> mapBeneficiarios(final List<Object[]> rows) {
        final List<DetalleSolicitudBeneficiarioDto> out = new ArrayList<>();
        if (rows == null || rows.isEmpty()) return out;
        for (Object[] r : rows) {
            // Orden según SELECT c_beneficiarios del SP
            DetalleSolicitudBeneficiarioDto d = new DetalleSolicitudBeneficiarioDto();
            d.setRut_beneficiario(toStr(r, 0));
            d.setNombre_razon_social_beneficiario(toStr(r, 1));
            d.setMail_beneficiario(toStr(r, 2));
            d.setTelefono_beneficiario(toStr(r, 3));
            d.setRegion_beneficiario(toStr(r, 4));
            d.setCiudad_beneficiario(toStr(r, 5));
            d.setComuna_beneficiario(toStr(r, 6));
            d.setDireccion_beneficiario(toStr(r, 7));
            d.setNumero_dir_beneficiario(toStr(r, 8));
            d.setDepartamento_block_beneficiario(toStr(r, 9));
            d.setCasa_beneficiario(toStr(r, 10));
            out.add(d);
        }
        return out;
    }

    private static List<DetalleSolicitudObservacionDto> mapObservaciones(final List<Object[]> rows) {
        final List<DetalleSolicitudObservacionDto> out = new ArrayList<>();
        if (rows == null || rows.isEmpty()) return out;
        for (Object[] r : rows) {
            // Orden SELECT c_observaciones:
            // 0 fecha_creacion_observacion
            // 1 fecha_correccion_observacion
            // 2 observacion
            // 3 id_coordinador        (VARCHAR2 → String)
            // 4 nombre_coordinador
            DetalleSolicitudObservacionDto d = new DetalleSolicitudObservacionDto();
            d.setFecha_creacion_observacion(toOdt(r[0]));
            d.setFecha_correccion_observacion(toOdt(r[1]));
            d.setObservacion(toStr(r, 2));
            d.setId_coordinador(toStr(r, 3));
            d.setNombre_coordinador(toStr(r, 4));
            out.add(d);
        }
        return out;
    }

    // ====== Helpers ======
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= MASK_TAIL ? "***" : ("***" + s.substring(s.length() - MASK_TAIL)); // PMD FIX
    }

    private static String toStr(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return String.valueOf(r[i]);
    }
    private static String toStr(final Object v) { return v == null ? null : String.valueOf(v); }

    private static Long toLong(final Object v) {
        if (v == null) return null;
        if (v instanceof Number n) return n.longValue();
        try { return Long.parseLong(v.toString().trim()); } catch (NumberFormatException e) { return null; } // PMD FIX
    }

    /**
     * Convierte diferentes tipos/formatos de timestamp a OffsetDateTime (UTC).
     * Soporta: Timestamp, java.util.Date, LocalDateTime, OffsetDateTime,
     *          oracle.sql.TIMESTAMP/TIMESTAMPTZ/TIMESTAMPLTZ (reflexión) y Strings Oracle comunes.
     */
    private static OffsetDateTime toOdt(final Object v) {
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

        // oracle.sql.TIMESTAMP / TIMESTAMPTZ / TIMESTAMPLTZ via reflexión
        final String cn = v.getClass().getName();
        if (cn.startsWith("oracle.sql.TIMESTAMP")) {
            try {
                var m = v.getClass().getMethod("timestampValue");
                Object tsObj = m.invoke(v);
                if (tsObj instanceof Timestamp ts2) {
                    return ts2.toInstant().atOffset(ZoneOffset.UTC);
                }
            } catch (Exception ignored) { /* noop */ }
        } else if (cn.startsWith("oracle.sql.TIMESTAMPTZ") || cn.startsWith("oracle.sql.TIMESTAMPLTZ")) {
            try {
                var m = v.getClass().getMethod("timestampValue");
                Object tsObj = m.invoke(v);
                if (tsObj instanceof Timestamp ts2) {
                    return ts2.toInstant().atOffset(ZoneOffset.UTC);
                }
            } catch (Exception ignored) { /* noop */ }
        }

        if (v instanceof CharSequence) {
            String s = v.toString().trim();
            s = s.replace(',', '.'); // normaliza "hh:mm:ss,SSS" → "hh:mm:ss.SSS"
            try { return OffsetDateTime.parse(s); } catch (Exception ignored) {}
            try { return java.time.Instant.parse(s).atOffset(ZoneOffset.UTC); } catch (Exception ignored) {}
            for (DateTimeFormatter f : ORA_TS_PATTERNS) {
                try {
                    LocalDateTime ldt = LocalDateTime.parse(s, f);
                    return ldt.atOffset(ZoneOffset.UTC);
                } catch (Exception ignored) { /* next */ }
            }
        }
        return null;
    }

    /**
     * Convierte un REF CURSOR a lista de filas (Object[]).
     * PMD FIX: ReturnEmptyCollectionRatherThanNull, CloseResource, tipos específicos.
     */
    @SuppressWarnings("unchecked")
    private static List<Object[]> toRows(final Object cursorVal) {
        if (cursorVal == null) {
            return Collections.emptyList(); // PMD FIX: nunca null
        }
        if (cursorVal instanceof List<?> list) {
            try {
                return (List<Object[]>) list; // preserva orden
            } catch (ClassCastException e) {
                return Collections.emptyList();
            }
        }
        if (cursorVal instanceof ResultSet rs) {
            // PMD FIX: CloseResource – try-with-resources
            try (rs) {
                final List<Object[]> rows = new ArrayList<>();
                final int cols = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    final Object[] arr = new Object[cols];
                    for (int i = 1; i <= cols; i++) {
                        arr[i - 1] = rs.getObject(i);
                    }
                    rows.add(arr);
                }
                return rows;
            } catch (SQLException e) { // PMD FIX: excepción específica
                return Collections.emptyList();
            }
        }
        return Collections.emptyList(); // PMD FIX
    }

    /** PMD FIX: AvoidMagicNumbers – usar LOG_MSG_MAX; sanitizar logs */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
    }
}
