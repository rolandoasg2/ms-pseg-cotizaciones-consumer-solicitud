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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMonedaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMonedaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarMonedaRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPListarMoneda
 * - OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * - Mapeo por índice según SELECT del SP
 * - Normalización de respuesta aquí (Service no normaliza)
 */
@Repository
public class ListarMonedaRepositoryImpl implements ListarMonedaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarMonedaRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarMoneda";

    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

 // Normalización estándar
    private static final String OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarMonedaResponseDto listar() throws PlataformaBaseException {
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
            final List<ListarMonedaItemDto> items = new ArrayList<>();

            if (rows != null) {
                for (Object[] row : rows) {
                    final ListarMonedaItemDto item = ListarMonedaItemDto.builder()
                            .id_moneda(toLong(row, 0))              
                            .nombre_moneda(toStr(row, 1))           
                            .fecha_creacion(toStr(row, 2))          
                            .usuario_creacion(toStr(row, 3))        
                            .fecha_modificacion(toStr(row, 4))     
                            .usuario_modificacion(toStr(row, 5))    
                            .build();
                    items.add(item);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarMonedaResponseDto resp = new ListarMonedaResponseDto();
            resp.setP_cursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización (estándar)
            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_MONEDA_ERR");
        }
    }

    // ===== Helpers =====
    private static Long toLong(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        final Object v = r[i];
        if (v instanceof Number) return ((Number) v).longValue();
        try { return Long.parseLong(v.toString().trim()); } catch (Exception ignore) { return null; }
    }

    private static String toStr(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }
}
