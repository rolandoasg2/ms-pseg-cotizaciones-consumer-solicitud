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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ConsultarMateriaAseguradaRepository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date; // PMD FIX: UnnecessaryFullyQualifiedName
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPConsultarMateriaAsegurada
 */
@SuppressWarnings("PMD.GodClass") // Clase orquestadora del SP con mapeo de 16 columnas y helpers; mantener cohesión sin cambiar contrato.
@Repository
public class ConsultarMateriaAseguradaRepositoryImpl implements ConsultarMateriaAseguradaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultarMateriaAseguradaRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPConsultarMateriaAsegurada";

    // IN
    private static final String P_ID_SOLICITUD   = "p_id_solicitud";
    private static final String P_ID_RUBRO       = "p_id_rubro";
    private static final String P_ID_TIPO_SEGURO = "p_id_tipo_seguro";

    // OUT
    private static final String P_CURSOR             = "p_cursor";
    private static final String VC_ESTADO            = "vcEstado";
    private static final String VC_ESTADO_CREACION   = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition / AvoidMagicNumbers
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP    = "ERROR EN SP";
    private static final int HTTP_OK = 200;
    private static final int HTTP_BAD_REQUEST = 400;
    private static final int MASK_TAIL    = 4;
    private static final int LOG_MSG_MAX  = 300;

    // Índices EXACTOS del SELECT del SP (0-based) — no alterar (PMD: AvoidMagicNumbers)
    private static final int IDX_ID_SECCION           = 0;
    private static final int IDX_DESC_SECCION         = 1;
    private static final int IDX_ID_LINEA             = 2;
    private static final int IDX_ID_POSICION          = 3;
    private static final int IDX_TIPO_DATO            = 4;
    private static final int IDX_VALOR_DATO           = 5;
    private static final int IDX_LARGO_DATO           = 6;
    private static final int IDX_DECIMALES_DATO       = 7;
    private static final int IDX_ID_LISTAPADRE        = 8;
    private static final int IDX_DESC_LISTAPADRE      = 9;
    private static final int IDX_ID_LISTAHIJO         = 10;
    private static final int IDX_DESC_LISTAHIJO       = 11;
    private static final int IDX_FECHA_CREACION       = 12;
    private static final int IDX_USUARIO_CREACION     = 13; // NUEVO/Corregido
    private static final int IDX_FECHA_MODIFICACION   = 14;
    private static final int IDX_USUARIO_MODIFICACION = 15;

    @PersistenceContext
    private EntityManager em;

    /** PMD FIX: AtLeastOneConstructor */
    public ConsultarMateriaAseguradaRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ConsultarMateriaAseguradaResponseDto ejecutarSpConsultarMateriaAsegurada(final ConsultarMateriaAseguradaRequestDto request) {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}=***{} {}=***{} {}=***{}",
                        SP_NAME,
                        P_ID_SOLICITUD,   tail4(request != null && request.getP_id_solicitud()   != null ? request.getP_id_solicitud().toPlainString()   : null),
                        P_ID_RUBRO,       tail4(request != null && request.getP_id_rubro()       != null ? request.getP_id_rubro().toPlainString()       : null),
                        P_ID_TIPO_SEGURO, tail4(request != null && request.getP_id_tipo_seguro() != null ? request.getP_id_tipo_seguro().toPlainString() : null));
            }

            final Long idSolicitud  = toLong(request != null ? request.getP_id_solicitud()   : null);
            final Long idRubro      = toLong(request != null ? request.getP_id_rubro()       : null);
            final Long idTipoSeguro = toLong(request != null ? request.getP_id_tipo_seguro() : null);

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD,   Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_RUBRO,       Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_TIPO_SEGURO, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR,         void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO,        String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD,   idSolicitud);
            sp.setParameter(P_ID_RUBRO,       idRubro);
            sp.setParameter(P_ID_TIPO_SEGURO, idTipoSeguro);

            sp.execute();

            // REF CURSOR → List<Object[]>, mapeo por índice (idéntico al SELECT del SP)
            @SuppressWarnings("unchecked") // PMD FIX: limitar el alcance del suppression
            final List<Object[]> rows = sp.getResultList();

            final List<ConsultarMateriaAseguradaItemDto> items = new ArrayList<>();
            if (rows != null) { // defensivo
                for (Object[] r : rows) {
                    final ConsultarMateriaAseguradaItemDto it = new ConsultarMateriaAseguradaItemDto();
                    it.setP_id_seccion(             toBig(r, IDX_ID_SECCION));
                    it.setP_descripcion_seccion(    toStr(r, IDX_DESC_SECCION));
                    it.setP_id_linea(               toBig(r, IDX_ID_LINEA));
                    it.setP_id_posicion(            toBig(r, IDX_ID_POSICION));
                    it.setP_tipo_dato(              toStr(r, IDX_TIPO_DATO));
                    it.setP_valor_dato(             toStr(r, IDX_VALOR_DATO));
                    it.setP_largo_dato(             toBig(r, IDX_LARGO_DATO));
                    it.setP_decimales_dato(         toBig(r, IDX_DECIMALES_DATO));
                    it.setP_id_listapadre(          toStr(r, IDX_ID_LISTAPADRE));
                    it.setP_descripcion_listapadre( toStr(r, IDX_DESC_LISTAPADRE));
                    it.setP_id_listahijo(           toStr(r, IDX_ID_LISTAHIJO));
                    it.setP_descripcion_listahijo(  toStr(r, IDX_DESC_LISTAHIJO));
                    it.setP_fecha_creacion(         toTs(r, IDX_FECHA_CREACION));
                    it.setP_usuario_creacion(       toStr(r, IDX_USUARIO_CREACION));
                    it.setP_fecha_modificacion(     toTs(r, IDX_FECHA_MODIFICACION));
                    it.setP_usuario_modificacion(   toStr(r, IDX_USUARIO_MODIFICACION));
                    items.add(it);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ConsultarMateriaAseguradaResponseDto resp = new ConsultarMateriaAseguradaResponseDto();
            resp.setP_cursor(items);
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
            // Alineado al patrón de referencia: nivel error y enum de mensaje
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_CONSULTAR_MATERIA_ASEGURADA_ERR, ex);
        }
    }

    /* ================= Helpers ================= */

    private static String toStr(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        return (v == null) ? null : v.toString();
    }

    private static Timestamp toTs(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;
        if (v instanceof Timestamp ts) return ts;
        if (v instanceof Date d) return new Timestamp(d.getTime()); // PMD FIX: import java.util.Date
        return null;
    }

    private static BigDecimal toBig(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;
        if (v instanceof BigDecimal b) return b;
        try {
            return new BigDecimal(v.toString());
        } catch (NumberFormatException ignore) { // PMD FIX: excepción específica
            return null;
        }
    }

    private static Long toLong(final BigDecimal v) {
        if (v == null) return null;
        try {
            return v.longValueExact();
        } catch (ArithmeticException ex) {
            return v.longValue();
        }
    }

    /** PMD FIX: AvoidMagicNumbers – usar constante de longitud */
    private static String tail4(final String s) {
        if (s == null) return "null";
        return s.length() <= MASK_TAIL ? s : s.substring(s.length() - MASK_TAIL);
    }

    /** PMD FIX: sanitiza mensajes para logging y limita tamaño (AvoidMagicNumbers). */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
    }
}
