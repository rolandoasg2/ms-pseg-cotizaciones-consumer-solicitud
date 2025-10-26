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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarTipoCuentaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarTipoCuentaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarTipoCuentaRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPListarTipoCuenta
 * - OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion
 * - Mapea por índice según SELECT del SP
 * - Normalización de respuesta aquí (Service no normaliza)
 */
@Repository
public class ListarTipoCuentaRepositoryImpl implements ListarTipoCuentaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarTipoCuentaRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarTipoCuenta";

    // OUT
    private static final String P_CURSOR = "p_cursor";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarTipoCuentaResponseDto listar() throws PlataformaBaseException {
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
            final List<ListarTipoCuentaItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] r : rows) {
                    final ListarTipoCuentaItemDto it = new ListarTipoCuentaItemDto();
                    // Orden según SELECT del SP:
                    // 0: id_tipo_cuenta (NUMBER)
                    // 1: nombre_tipo_cuenta (VARCHAR2)
                    // 2: fecha_creacion (String por TO_CHAR)
                    // 3: usuario_creacion (VARCHAR2)
                    // 4: fecha_modificacion (String por TO_CHAR)
                    // 5: usuario_modificacion (VARCHAR2)
                    it.setId_tipo_cuenta(toLong(r, 0));
                    it.setNombre_tipo_cuenta(toStr(r, 1));
                    it.setFecha_creacion(toStr(r, 2));
                    it.setUsuario_creacion(toStr(r, 3));
                    it.setFecha_modificacion(toStr(r, 4));
                    it.setUsuario_modificacion(toStr(r, 5));
                    items.add(it);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarTipoCuentaResponseDto resp = new ListarTipoCuentaResponseDto();
            resp.setP_cursor(items);
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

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
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_TIPO_CUENTA_ERR");
        }
    }

    // ===== Helpers =====
    private static String toStr(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        return r[i].toString();
    }
    private static Long toLong(Object[] r, int i) {
        if (r == null || i < 0 || i >= r.length || r[i] == null) return null;
        Object v = r[i];
        if (v instanceof Number) return ((Number) v).longValue();
        try { return Long.parseLong(v.toString()); } catch (Exception ignore) { return null; }
    }
}
