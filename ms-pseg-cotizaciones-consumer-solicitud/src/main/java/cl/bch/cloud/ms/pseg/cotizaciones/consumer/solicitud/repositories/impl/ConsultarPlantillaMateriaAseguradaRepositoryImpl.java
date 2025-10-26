/*
 * =============================================================================
 * RepositoryImpl: invoca pcseSPConsultarPlantillaMateriaAsegurada.
 * IN : p_id_rubro, p_id_tipo_seguro
 * OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * Normaliza (codigo/mensaje) según vcEstado.
 * Agrupa por (rubro,tipo,seccion,linea,posicion) para construir p_lista.
 * =============================================================================
 */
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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaListaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ConsultarPlantillaMateriaAseguradaRepository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.*;

@Repository
public class ConsultarPlantillaMateriaAseguradaRepositoryImpl implements ConsultarPlantillaMateriaAseguradaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultarPlantillaMateriaAseguradaRepositoryImpl.class);

    private static final String SP_NAME             = "pcseSPConsultarPlantillaMateriaAsegurada";
    // IN
    private static final String P_ID_RUBRO          = "p_id_rubro";
    private static final String P_ID_TIPO_SEGURO    = "p_id_tipo_seguro";
    // OUT
    private static final String P_CURSOR            = "p_cursor";
    private static final String VC_ESTADO           = "vcEstado";
    private static final String VC_ESTADO_CREACION  = "vcEstadoCreacion";

    private static final String OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    @PersistenceContext
    private EntityManager em;

    /** Clave de agrupación para consolidar p_lista por campo. */
    private static final class Key {
        final Long idRubro, idTipoSeguro, idSeccion;
        final Integer idLinea, idPosicion;
        Key(Long r, Long t, Long s, Integer l, Integer p) {
            this.idRubro = r; this.idTipoSeguro = t; this.idSeccion = s; this.idLinea = l; this.idPosicion = p;
        }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Key k)) return false;
            return Objects.equals(idRubro, k.idRubro)
                && Objects.equals(idTipoSeguro, k.idTipoSeguro)
                && Objects.equals(idSeccion, k.idSeccion)
                && Objects.equals(idLinea, k.idLinea)
                && Objects.equals(idPosicion, k.idPosicion);
        }
        @Override public int hashCode() { return Objects.hash(idRubro, idTipoSeguro, idSeccion, idLinea, idPosicion); }
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    @SuppressWarnings("unchecked")
    public ConsultarPlantillaMateriaAseguradaResponseDto consultar(final Long idRubro, final Long idTipoSeguro)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}=***{} {}=***{}",
                        SP_NAME, P_ID_RUBRO, maskId(idRubro), P_ID_TIPO_SEGURO, maskId(idTipoSeguro));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_RUBRO,         Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_TIPO_SEGURO,   Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR,           void.class,   ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO,          String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_RUBRO, idRubro);
            sp.setParameter(P_ID_TIPO_SEGURO, idTipoSeguro);
            sp.execute();

            final List<Object[]> rows = sp.getResultList();

            // Mantiene el orden de aparición del cursor (como en la versión antigua)
            final Map<Key, ConsultarPlantillaMateriaAseguradaItemDto> map = new LinkedHashMap<>();

            if (rows != null) {
                for (Object[] r : rows) {
                    // Índices EXACTOS del SELECT del SP (versión antigua):
                    //  0:p_id_rubro
                    //  1:p_id_tipo_seguro
                    //  2:p_id_seccion
                    //  3:p_descripcion_seccion
                    //  4:p_id_linea
                    //  5:p_id_posicion
                    //  6:p_tipo_dato
                    //  7:p_valor_dato
                    //  8:p_largo_dato
                    //  9:p_decimales_dato
                    // 10:p_id_listapadre
                    // 11:p_descripcion_listapadre
                    // 12:p_id_listahijo
                    // 13:p_descripcion_listahijo
                    // 14:p_fecha_creacion
                    // 15:p_usuario_creacion
                    // 16:p_fecha_modificacion
                    // 17:p_usuario_modificacion
                    final Long           v_id_rubro         = toLong(r, 0);
                    final Long           v_id_tipo_seguro   = toLong(r, 1);
                    final Long           v_id_seccion       = toLong(r, 2);
                    final String         v_desc_seccion     = toStr (r, 3);
                    final Integer        v_id_linea         = toInt (r, 4);
                    final Integer        v_id_posicion      = toInt (r, 5);
                    final String         v_tipo_dato        = toStr (r, 6);
                    final String         v_valor_dato       = toStr (r, 7);
                    final Integer        v_largo_dato       = toInt (r, 8);
                    final Integer        v_decimales_dato   = toInt (r, 9);
                    final Long           v_id_listapadre    = toLong(r,10);
                    final String         v_desc_listapadre  = toStr (r,11);
                    final Long           v_id_listahijo     = toLong(r,12);
                    final String         v_desc_listahijo   = toStr (r,13);
                    final OffsetDateTime v_fec_cre          = toOdt (r,14);
                    final String         v_usr_cre          = toStr (r,15);
                    final OffsetDateTime v_fec_mod          = toOdt (r,16);
                    final String         v_usr_mod          = toStr (r,17);

                    final Key key = new Key(v_id_rubro, v_id_tipo_seguro, v_id_seccion, v_id_linea, v_id_posicion);
                    ConsultarPlantillaMateriaAseguradaItemDto dto = map.get(key);
                    if (dto == null) {
                        dto = new ConsultarPlantillaMateriaAseguradaItemDto();
                        // camelCase internos (JSON expone snake_case por @JsonProperty en el DTO)
                        dto.setIdRubro(v_id_rubro);
                        dto.setIdTipoSeguro(v_id_tipo_seguro);
                        dto.setIdSeccion(v_id_seccion);
                        dto.setDescripcionSeccion(v_desc_seccion);
                        dto.setIdLinea(v_id_linea);
                        dto.setIdPosicion(v_id_posicion);
                        dto.setTipoDato(v_tipo_dato);
                        dto.setValorDato(v_valor_dato);
                        dto.setLargoDato(v_largo_dato);
                        dto.setDecimalesDato(v_decimales_dato);
                        dto.setIdListapadre(v_id_listapadre);
                        dto.setDescripcionListapadre(v_desc_listapadre);
                        // Auditoría en el mismo orden y formato ISO-8601 con offset
                        dto.setFechaCreacion(fmt(v_fec_cre));
                        dto.setUsuarioCreacion(v_usr_cre);
                        dto.setFechaModificacion(fmt(v_fec_mod));
                        dto.setUsuarioModificacion(v_usr_mod);
                        // Siempre lista no nula (para que salga "p_lista": [])
                        dto.setLista(new ArrayList<>());

                        map.put(key, dto);
                    }

                    // Si corresponde, agregamos opciones a p_lista sin duplicarlas
                    if ("LISTA".equalsIgnoreCase(v_tipo_dato) && v_id_listahijo != null) {
                        final List<ConsultarPlantillaMateriaAseguradaListaItemDto> l = dto.getLista();
                        final boolean exists = l.stream().anyMatch(li ->
                                Objects.equals(li.getIdListahijo(), v_id_listahijo));
                        if (!exists) {
                            l.add(ConsultarPlantillaMateriaAseguradaListaItemDto.builder()
                                    .idListahijo(v_id_listahijo)
                                    .descripcionListahijo(v_desc_listahijo)
                                    .build());
                        }
                    }
                }
            }

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ConsultarPlantillaMateriaAseguradaResponseDto resp = new ConsultarPlantillaMateriaAseguradaResponseDto();
            // Tu DTO actual expone el campo como "cursor" (camelCase) y lo serializa como "p_cursor"
            resp.setCursor(new ArrayList<>(map.values()));
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.trim().isEmpty()) ? vcDetalle : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()));
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_CONSULTA_PLANTILLA_ERR");
        }
    }

    /* ================= Helpers ================= */
    private static String fmt(final OffsetDateTime odt) {
        return odt == null ? null : odt.toString(); // p.ej. 2025-10-01T17:35:06-03:00
    }
    private static Long toLong(final Object[] r, final int i) {
        final BigDecimal b = toBig(r, i);
        return b == null ? null : b.longValue();
    }
    private static Integer toInt(final Object[] r, final int i) {
        final BigDecimal b = toBig(r, i);
        return b == null ? null : b.intValue();
    }
    private static BigDecimal toBig(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;
        if (v instanceof BigDecimal b) return b;
        try { return new BigDecimal(v.toString()); } catch (Exception ignore) { return null; }
    }
    private static String toStr(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        return (v == null) ? null : v.toString();
    }
    private static OffsetDateTime toOdt(final Object[] r, final int i) {
        if (r == null || i < 0 || i >= r.length) return null;
        final Object v = r[i];
        if (v == null) return null;
        if (v instanceof OffsetDateTime odt) return odt;
        if (v instanceof Timestamp ts)
            return ts.toInstant().atZone(ZoneId.systemDefault()).toOffsetDateTime();
        if (v instanceof java.util.Date d)
            return new Timestamp(d.getTime()).toInstant().atZone(ZoneId.systemDefault()).toOffsetDateTime();
        if (v instanceof java.time.LocalDateTime ldt)
            return ldt.atZone(ZoneId.systemDefault()).toOffsetDateTime();
        try { return OffsetDateTime.parse(v.toString()); } catch (Exception ignore) { return null; }
    }
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
        }
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
