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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarEstadosItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarEstadosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarEstadosRepository;

import java.util.ArrayList;
import java.util.List;


/**
 * RepositoryImpl: invoca pcseSPListarEstados.
 * OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * Normaliza la respuesta (código y mensaje) según vcEstado.
 */

@Repository
public class ListarEstadosRepositoryImpl implements ListarEstadosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarEstadosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarEstados";

    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition - evitar "OK" literal en if
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";
    
    @PersistenceContext
    private EntityManager em;


    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarEstadosResponseDto listar() throws PlataformaBaseException {
    	try {
    		if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Invocando {}", SP_NAME);
        }

    		final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                .registerStoredProcedureParameter(P_CURSOR, void.class, ParameterMode.REF_CURSOR)
                .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

        sp.execute();

        
        // === REF CURSOR -> filas ===
        @SuppressWarnings("unchecked")
        final List<Object[]> rows = sp.getResultList();
        final List<ListarEstadosItemDto> items = new ArrayList<>();
        if (rows != null) {
            for (Object[] row : rows) {
                final ListarEstadosItemDto item = ListarEstadosItemDto.builder()
                        .id_estado_solicitud(toLong(row, 0))
                        .nombre_estado(toStr(row, 1))
                        .color_estado(toStr(row, 2))
                        .background_estado(toStr(row, 3))
                        .build();
                items.add(item);
            }
        }

        final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
        final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

        final ListarEstadosResponseDto resp = new ListarEstadosResponseDto();
        resp.setP_cursor(items);        
        resp.setVcEstado(vcEstado);
        resp.setVcEstadoCreacion(vcEstadoCreacion);
        
        // PMD FIX: AvoidLiteralsInIfCondition – usamos constante
        if (ESTADO_OK.equalsIgnoreCase(vcEstado)) {
            resp.setCodigo(200);
            resp.setMensaje(ESTADO_OK);
        } else {
            resp.setCodigo(400);
            resp.setMensaje(vcEstadoCreacion != null ? vcEstadoCreacion : ERR_SP);
            
        }
        

        return resp;

    } catch (Exception ex) {
        LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
        throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTAR_ESTADOS_ERR, ex);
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
        try { return (s == null || s.isBlank()) ? null : Long.parseLong(s); } catch (Exception e) { return null; }
    }
}