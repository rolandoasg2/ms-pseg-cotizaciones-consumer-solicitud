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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarSolicitudesRepository;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Repository
public class ListarSolicitudesRepositoryImpl implements ListarSolicitudesRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarSolicitudesRepositoryImpl.class);
    private static final String SP_NAME = "pcseSPListarSolicitudes";

    // OUT param names (idénticos al SP)
    private static final String P_CURSOR              = "p_cursor";
    private static final String P_EN_PROCESO          = "p_EnProceso";
    private static final String P_ESPERANDO_RESPUESTA = "p_EsperandoRespuesta";
    private static final String P_APROBADAS           = "p_Aprobadas";
    private static final String P_CON_OBSERVACIONES   = "p_ConObservaciones";
    private static final String VC_ESTADO             = "vcEstado";
    private static final String VC_ESTADO_CREACION    = "vcEstadoCreacion";

    // IN param names
    private static final String P_ID_USUARIO          = "p_id_usuario";
    private static final String P_FECHA               = "p_fecha";
    private static final String P_TIPO_USUARIO        = "p_tipo_usuario";

    // Formato salida fecha/hora
    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarSolicitudesResponseDto listar(final String idUsuario,
                                               final String fechaDdMMyyyy,
                                               final String tipoUsuario) throws PlataformaBaseException {

        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME); // INFO sin datos sensibles
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("Invocando {} ({}='{}', {}='{}', {}='{}')",
                        SP_NAME,
                        P_ID_USUARIO, maskTail(sanitizeForLogging(idUsuario)),
                        P_FECHA, sanitizeForLogging(fechaDdMMyyyy),
                        P_TIPO_USUARIO, sanitizeForLogging(tipoUsuario));
            }

            final Date fechaSql = parseDdMMyyyyToSqlDate(fechaDdMMyyyy);
            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_USUARIO,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FECHA,        Date.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR,       void.class,   ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(P_EN_PROCESO,          Integer.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(P_ESPERANDO_RESPUESTA, Integer.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(P_APROBADAS,           Integer.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(P_CON_OBSERVACIONES,   Integer.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO,             String.class,  ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION,    String.class,  ParameterMode.OUT);

            sp.setParameter(P_ID_USUARIO, idUsuario);
            sp.setParameter(P_FECHA, fechaSql);
            sp.setParameter(P_TIPO_USUARIO, tipoUsuario);

            sp.execute();

            // Leer filas del cursor
            final List<ListarSolicitudesItemDto> items = new ArrayList<>();
            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            if (rows != null) {
                for (Object[] r : rows) {
                    final ListarSolicitudesItemDto it = new ListarSolicitudesItemDto();
                    // Orden de columnas del SELECT del SP
                    it.setId_solicitud(toLong(r[0]));
                    it.setFecha_creacion(tsToString(r[1]));
                    it.setRut_contratante(toStr(r[2]));
                    it.setNombre_razon_social_contratante(toStr(r[3]));
                    it.setId_rubro(toLong(r[4]));
                    it.setNombre_rubro(toStr(r[5]));
                    it.setId_tipo_seguro(toLong(r[6]));
                    it.setNombre_tipo_seguro(toStr(r[7]));
                    it.setNombre_ejecutivo_banco(toStr(r[8]));
                    it.setNombre_coordinador(toStr(r[9]));
                    it.setId_estado_solicitud(toInt(r[10]));
                    it.setDescripcion_estado(toStr(r[11]));
                    items.add(it);
                }
            }

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarSolicitudesResponseDto resp = new ListarSolicitudesResponseDto();
            resp.setP_cursor(items);
            resp.setP_EnProceso(toIntObj(sp.getOutputParameterValue(P_EN_PROCESO)));
            resp.setP_EsperandoRespuesta(toIntObj(sp.getOutputParameterValue(P_ESPERANDO_RESPUESTA)));
            resp.setP_Aprobadas(toIntObj(sp.getOutputParameterValue(P_APROBADAS)));
            resp.setP_ConObservaciones(toIntObj(sp.getOutputParameterValue(P_CON_OBSERVACIONES)));
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }
            return resp;

        } catch (PlataformaBaseException e) {
            throw e;
        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}", SP_NAME, ex); // sin datos de negocio
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_SOLICITUDES_ERR");
        }
    }

    // ===== Helpers de mapeo/fecha/logs =====
    private static String toStr(Object o) { return o == null ? null : o.toString(); }
    private static Long toLong(Object o) { return (o instanceof Number) ? ((Number)o).longValue() : null; }
    private static Integer toInt(Object o) { return (o instanceof Number) ? ((Number)o).intValue() : null; }
    private static Integer toIntObj(Object o) { return toInt(o); }

    private static String tsToString(Object o) {
        if (o == null) return null;
        if (o instanceof Timestamp) return TS_FMT.format(((Timestamp) o).toInstant());
        if (o instanceof java.util.Date) return TS_FMT.format(((java.util.Date) o).toInstant());
        return o.toString();
    }

    /** dd/MM/yyyy -> java.sql.Date */
    private static java.sql.Date parseDdMMyyyyToSqlDate(final String s) throws ParseException {
        final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", new Locale("es", "CL"));
        sdf.setLenient(false);
        final java.util.Date util = sdf.parse(s);
        return new java.sql.Date(util.getTime());
    }

    private static String maskTail(String v) {
        if (v == null) return null;
        return v.length() <= 4 ? "***" : ("***" + v.substring(v.length() - 4));
    }

    private static String sanitizeForLogging(String input) {
        if (input == null) return null;
        String s = input.replaceAll("[\\r\\n\\t]", " ").replaceAll("\\p{Cntrl}", "");
        if (s.length() > 200) s = s.substring(0, 200) + "…";
        return s;
    }
}
