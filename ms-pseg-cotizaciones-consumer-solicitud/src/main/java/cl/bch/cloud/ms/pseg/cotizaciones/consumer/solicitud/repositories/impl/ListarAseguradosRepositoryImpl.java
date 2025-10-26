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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarAseguradosRepository;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


/**
 * RepositoryImpl: invoca pcseSPListarAsegurados.
 * IN : p_id_solicitud
 * OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * 
 * Normaliza la respuesta (código y mensaje) según vcEstado.
 */
@Repository
public class ListarAseguradosRepositoryImpl implements ListarAseguradosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarAseguradosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarAsegurados";

    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    // OUT
    private static final String P_CURSOR       = "p_cursor";
    private static final String VC_ESTADO      = "vcEstado";
    private static final String VC_ESTADO_CRE  = "vcEstadoCreacion";

    // Normalización estándar BCH
    private static final String OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    // Formato de fechas
    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarAseguradosResponseDto listar(final Long idSolicitud) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}", SP_NAME, P_ID_SOLICITUD, maskId(idSolicitud));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CRE, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, idSolicitud);
            sp.execute();            
            // === REF CURSOR -> lista de asegurados ===
            final Object cursorObj = sp.getOutputParameterValue(P_CURSOR);
            final List<ListarAseguradosItemDto> items = new ArrayList<>();

            if (cursorObj instanceof ResultSet rs) {
                try (rs) {
                    while (rs.next()) {
                        final ListarAseguradosItemDto it = new ListarAseguradosItemDto();
                        it.setRutAsegurado(rs.getString("rut_asegurado"));
                        it.setNombreRazonSocialAsegurado(rs.getString("nombre_razon_social_asegurado"));
                        it.setMailAsegurado(rs.getString("mail_asegurado"));
                        it.setTelefonoAsegurado(rs.getString("telefono_asegurado"));
                        it.setRegionAsegurado(rs.getString("region_asegurado"));
                        it.setCiudadAsegurado(rs.getString("ciudad_asegurado"));
                        it.setComunaAsegurado(rs.getString("comuna_asegurado"));
                        it.setDireccionAsegurado(rs.getString("direccion_asegurado"));
                        it.setNumeroDirAsegurado(rs.getString("numero_dir_asegurado"));
                        it.setDepartamentoBlockAsegurado(rs.getString("departamento_block_asegurado"));
                        it.setCasaAsegurado(rs.getString("casa_asegurado"));

                        Timestamp fc = rs.getTimestamp("fecha_creacion");
                        it.setFechaCreacion(fc != null ? TS_FMT.format(fc.toInstant()) : null);
                        it.setUsuarioCreacion(rs.getString("usuario_creacion"));
                        Timestamp fm = rs.getTimestamp("fecha_modificacion");
                        it.setFechaModificacion(fm != null ? TS_FMT.format(fm.toInstant()) : null);
                        it.setUsuarioModificacion(rs.getString("usuario_modificacion"));

                        items.add(it);
                    }
                }
            }
            
            // === OUT parameters ===
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CRE);

            final ListarAseguradosResponseDto resp = new ListarAseguradosResponseDto();
            resp.setP_cursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);
            
            // === Normalización BCH ===
            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {} para solicitud={}. Causa: {}", SP_NAME, idSolicitud, safeMsg(ex.getMessage()));
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_ASEGURADOS_ERR");
        }
    }

    /* ================= Helpers ================= */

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