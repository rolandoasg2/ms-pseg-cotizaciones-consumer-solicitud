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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarCompaniasContactadasRepository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPlistarCompaniasContactadas
 * IN : p_id_solicitud
 * OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * Mapeo por índice EXACTO al SELECT del SP.
 */
@Repository
public class ListarCompaniasContactadasRepositoryImpl implements ListarCompaniasContactadasRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarCompaniasContactadasRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPlistarCompaniasContactadas";

    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public ListarCompaniasContactadasResponseDto listar(final Long p_id_solicitud) throws PlataformaBaseException {
        try {
            if (p_id_solicitud == null) {
                throw new IllegalArgumentException("p_id_solicitud requerido");
            }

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

            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ListarCompaniasContactadasItemDto> items = new ArrayList<>();

            if (rows != null) {
                for (Object[] r : rows) {
                    final ListarCompaniasContactadasItemDto it = new ListarCompaniasContactadasItemDto();
                    // === Orden por índice EXACTO al SELECT del SP ===
                    it.setP_id_compania_seguro(toLong(r, 0));
                    it.setP_nombre_compania_seguro(toStr(r, 1));
                    it.setP_id_estado_cotizacion(toLong(r, 2));
                    it.setP_id_nombre_estado_cotizacion(toStr(r, 3));
                    it.setP_fecha_creacion_cotizacion(toOdt(r, 4));
                    it.setP_id_fecha_envio_cotizacion(toOdt(r, 5));
                    it.setP_id_fecha_recepcion_cotizacion(toOdt(r, 6));
                    it.setP_id_fecha_aprob_recha_cotizacion(toOdt(r, 7));
                    it.setP_id_detalle_solicitud_cotizacion(toStr(r, 8));
                    it.setP_id_moneda(toLong(r, 9));
                    it.setP_nombre_moneda(toStr(r, 10));
                    it.setP_valor_prima_neta(toBigDec(r, 11));
                    it.setP_valor_prima_afecta(toBigDec(r, 12));
                    it.setP_valor_prima_bruta(toBigDec(r, 13));
                    it.setP_id_medio_de_pago(toLong(r, 14));
                    it.setP_nombre_medio_de_pago(toStr(r, 15));
                    it.setP_id_banco(toLong(r, 16));
                    it.setP_nombre_banco(toStr(r, 17));
                    it.setP_id_tipo_cuenta(toLong(r, 18));
                    it.setP_nombre_tipo_cuenta(toStr(r, 19));
                    it.setP_nro_cuenta(toStr(r, 20));
                    it.setP_cantidad_cuotas(toLong(r, 21));
                    it.setP_fecha_inicio_vigencia(toOdt(r, 22));
                    it.setP_fecha_termino_vigencia(toOdt(r, 23));
                    it.setP_dia_vencimiento_primera_cuota(toOdt(r, 24));
                    it.setP_dias_transcurridos(toLong(r, 25)); // NUEVO CAMPO (índice 25)
                    it.setP_id_cotizacion_compania(toStr(r, 26));
                    it.setP_ruta_cotizacion_compania(toStr(r, 27));
                    it.setP_id_cotizacion_propuesta(toStr(r, 28));
                    it.setP_ruta_cotizacion_propuesta(toStr(r, 29));
                    it.setP_fecha_creacion(toOdt(r, 30));
                    it.setP_usuario_creacion(toStr(r, 31));
                    it.setP_fecha_modificacion(toOdt(r, 32));
                    it.setP_usuario_modificacion(toStr(r, 33));

                    items.add(it);
                }
            }

            // === Bloque de normalización EXACTO como tu ejemplo ===
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarCompaniasContactadasResponseDto resp = new ListarCompaniasContactadasResponseDto();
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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_COMPANIAS_CONTACTADAS_ERROR");
        }
    }

    // ===== Helpers =====
    private static String toStr(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        return (v == null) ? null : v.toString();
    }

    private static Long toLong(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;
        if (v instanceof Number) return ((Number) v).longValue();
        try { return Long.parseLong(v.toString().trim()); } catch (Exception e) { return null; }
    }

    private static BigDecimal toBigDec(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;
        if (v instanceof BigDecimal) return (BigDecimal) v;
        try { return new BigDecimal(v.toString().trim()); } catch (Exception e) { return null; }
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

    /** Enmascara el ID dejando sólo los últimos 4 dígitos. */
    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
