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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMedioPagoItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMedioPagoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarMedioPagoRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPListarMedioPago
 */
@Repository
public class ListarMedioPagoRepositoryImpl implements ListarMedioPagoRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarMedioPagoRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarMedioPago";

    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarMedioPagoResponseDto listar() throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.execute();

            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ListarMedioPagoItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] r : rows) {
                    final ListarMedioPagoItemDto it = new ListarMedioPagoItemDto();
                    // Orden SELECT:
                    // 0 id_medio_de_pago (NUMBER) 1 nombre_medio_de_pago (VARCHAR2)
                    // 2 fecha_creacion (String 'YYYY-MM-DD')
                    // 3 usuario_creacion 4 fecha_modificacion (String 'YYYY-MM-DD')
                    // 5 usuario_modificacion
                    it.setId_medio_de_pago(toLong(r, 0));
                    it.setNombre_medio_de_pago(toStr(r, 1));
                    it.setFecha_creacion(toStr(r, 2));
                    it.setUsuario_creacion(toStr(r, 3));
                    it.setFecha_modificacion(toStr(r, 4));
                    it.setUsuario_modificacion(toStr(r, 5));
                    items.add(it);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarMedioPagoResponseDto resp = new ListarMedioPagoResponseDto();
            resp.setP_cursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización (estándar)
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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_MEDIO_PAGO_ERR");
        }
    }

    // ===== Helpers =====
    private static Long toLong(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return (r[i] instanceof Number) ? ((Number) r[i]).longValue() : parseLongSafe(r[i].toString());
    }
    private static String toStr(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }
    private static Long parseLongSafe(String s) {
        try { return (s == null || s.isBlank()) ? null : Long.parseLong(s.trim()); } catch (Exception e) { return null; }
    }
}
