/*
 * =============================================================================
 * RepositoryImpl : ListarBancoRepositoryImpl
 * SP             : pcseSPListarBanco
 * OUT            : p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * Normalización  : codigo/mensaje según vcEstado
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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBancoItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBancoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarBancoRepository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ListarBancoRepositoryImpl implements ListarBancoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarBancoRepositoryImpl.class);

    private static final String SP_NAME            = "pcseSPListarBanco";
    private static final String P_CURSOR           = "p_cursor";
    private static final String VC_ESTADO          = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    private static final String OK     = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarBancoResponseDto listar() throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_CURSOR,            void.class,  ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO,          String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.execute();

            // === REF CURSOR -> filas ===
            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ListarBancoItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] r : rows) {
                    // Índices según SELECT del SP:
                    // 0:id_banco, 1:nombre_banco, 2:fecha_creacion(TO_CHAR),
                    // 3:usuario_creacion, 4:fecha_modificacion(TO_CHAR), 5:usuario_modificacion
                    final ListarBancoItemDto it = ListarBancoItemDto.builder()
                            .idBanco            (toLong(r, 0))
                            .nombreBanco        (toStr (r, 1))
                            .fechaCreacion      (toStr (r, 2))
                            .usuarioCreacion    (toStr (r, 3))
                            .fechaModificacion  (toStr (r, 4))
                            .usuarioModificacion(toStr (r, 5))
                            .build();
                    items.add(it);
                }
            }

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarBancoResponseDto resp = new ListarBancoResponseDto();
            resp.setCursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización BCH
            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()));
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_BANCO_ERR");
        }
    }

    /* ================= Helpers ================= */
    private static Long toLong(final Object[] row, final int i) {
        if (row == null || i < 0 || i >= row.length || row[i] == null) return null;
        return (row[i] instanceof Number) ? ((Number) row[i]).longValue() : parseLongSafe(row[i].toString());
    }
    private static String toStr(final Object[] row, final int i) {
        if (row == null || i < 0 || i >= row.length || row[i] == null) return null;
        return row[i].toString();
    }
    private static Long parseLongSafe(final String s) {
        try { return (s == null || s.isBlank()) ? null : Long.parseLong(s); }
        catch (Exception ignore) { return null; }
    }
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
