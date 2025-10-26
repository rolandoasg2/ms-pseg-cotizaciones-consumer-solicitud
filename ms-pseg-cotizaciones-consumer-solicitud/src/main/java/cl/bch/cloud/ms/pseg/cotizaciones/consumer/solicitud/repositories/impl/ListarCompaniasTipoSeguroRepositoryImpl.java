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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarCompaniasTipoSeguroRepository;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: pcseSPListarCompaniasTipoSeguro
 * IN : p_id_solicitud, p_rubro, p_tipo_seguro
 * OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * Mapeo por índice a nombres minúsculos (snake_case) en el DTO.
 */
@Repository
public class ListarCompaniasTipoSeguroRepositoryImpl implements ListarCompaniasTipoSeguroRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarCompaniasTipoSeguroRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarCompaniasTipoSeguro";

    // IN
   // private static final String P_ID_SOLICITUD = "p_id_solicitud";
    private static final String P_RUBRO = "p_rubro";
    private static final String P_TIPO_SEGURO = "p_tipo_seguro";
    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarCompaniasTipoSeguroResponseDto listar(Long p_rubro, Long p_tipo_seguro)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={} {}={} {}={}",
                        SP_NAME,
                        //P_ID_SOLICITUD, maskId(p_id_solicitud),
                        P_RUBRO, maskId(p_rubro),
                        P_TIPO_SEGURO, maskId(p_tipo_seguro));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                   // .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUBRO, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_SEGURO, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            //sp.setParameter(P_ID_SOLICITUD, p_id_solicitud);
            sp.setParameter(P_RUBRO, p_rubro);
            sp.setParameter(P_TIPO_SEGURO, p_tipo_seguro);

            sp.execute();

            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ListarCompaniasTipoSeguroItemDto> items = new ArrayList<>();

            if (rows != null) {
                for (Object[] r : rows) {
                    final ListarCompaniasTipoSeguroItemDto it = new ListarCompaniasTipoSeguroItemDto();
                    // Orden exacto del SELECT del SP:
                    it.setId_compania_seguro(toLong(r, 0));         // id_compania_seguro
                    it.setRut_compania_seguro(toStr(r, 1));         // rut_compania_seguro
                    it.setNombre_compania_seguro(toStr(r, 2));      // nombre_compania_seguro
                    it.setDireccion_compania_seguro(toStr(r, 3));   // direccion_compania_seguro
                    it.setTelefono_compania_seguro(toStr(r, 4));    // telefono_compania_seguro
                    it.setCorreo_compania_seguro(toStr(r, 5));      // correo_compania_seguro
                    it.setId_ejecutivo_cia(toLong(r, 6));           // id_ejecutivo_cia
                    it.setNombre_ejecutivo_cia(toStr(r, 7));        // nombre_ejecutivo_cia
                    it.setCorreo_ejecutivo_cia(toStr(r, 8));        // correo_ejecutivo_cia
                    it.setFecha_creacion(toOdt(r, 9));              // fecha_creacion
                    it.setUsuario_creacion(toStr(r, 10));           // usuario_creacion
                    it.setFecha_modificacion(toOdt(r, 11));         // fecha_modificacion
                    it.setUsuario_modificacion(toStr(r, 12));       // usuario_modificacion
                    items.add(it);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarCompaniasTipoSeguroResponseDto resp = new ListarCompaniasTipoSeguroResponseDto();
            resp.setP_cursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización BCH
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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_COMP_TIPO_SEGURO_ERR");
        }
    }

    // ===== Helpers =====
    private static String toStr(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }

    private static Long toLong(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return (r[i] instanceof Number) ? ((Number) r[i]).longValue() : parseLongSafe(r[i].toString());
    }

    private static Long parseLongSafe(String s) {
        try { return (s == null || s.isBlank()) ? null : Long.parseLong(s.trim()); }
        catch (Exception ignore) { return null; }
    }

    /** Convierte DATE/TIMESTAMP -> OffsetDateTime (UTC). */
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
        String s = String.valueOf(id);
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
