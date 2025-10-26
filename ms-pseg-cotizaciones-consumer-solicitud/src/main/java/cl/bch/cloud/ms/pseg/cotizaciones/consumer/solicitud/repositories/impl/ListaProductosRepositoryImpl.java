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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListaProductosRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del repositorio para invocar el procedimiento almacenado pcseSPListaProductos.
 * Normaliza la respuesta según vcEstado (código 200 para OK, 400 para errores).
 */
@Repository
public class ListaProductosRepositoryImpl implements ListaProductosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListaProductosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListaProductos";
    // IN
    private static final String P_ID_RUBRO = "p_id_rubro";
    // OUT
    private static final String C_TIPO_SEGUROS = "c_TipoSeguros";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition - usar constante para comparar estado
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    // PMD FIX: AvoidMagicNumbers - constantes para 4 y 300
    private static final int HTTP_OK = 200;
    private static final int HTTP_BAD_REQUEST = 400;
    private static final int MASK_TAIL   = 4;
    private static final int LOG_MSG_MAX = 300;

    // Índices de columnas del REF CURSOR
    private static final int IDX_ID_RUBRO = 0;
    private static final int IDX_ID_TIPO_SEGURO = 1;
    private static final int IDX_NOMBRE_TIPO_SEGURO = 2;
    private static final int IDX_PRODUCTO_ISOL = 3;
    private static final int IDX_ESTADO_TIPO_SEGURO = 4;
    private static final int IDX_FECHA_CREACION = 5;
    private static final int IDX_USUARIO_CREACION = 6;
    private static final int IDX_FECHA_MODIFICACION = 7;
    private static final int IDX_USUARIO_MODIFICACION = 8;

    @PersistenceContext
    private EntityManager em;

    /** Constructor requerido por el contenedor/proxy (PMD: AtLeastOneConstructor). */
    public ListaProductosRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListaProductosResponseDto listar(final Long idRubro) throws PlataformaBaseException {
        try {
            LOGGER.info("Invocando {}", SP_NAME);
            LOGGER.debug("{} {}={}", SP_NAME, P_ID_RUBRO, maskId(idRubro));

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_RUBRO, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(C_TIPO_SEGUROS, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_RUBRO, idRubro);
            sp.execute();

            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();
            final List<ListaProductosItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] row : rows) {
                    final ListaProductosItemDto item = ListaProductosItemDto.builder()
                            .id_rubro(toLong(row, IDX_ID_RUBRO))
                            .id_tipo_seguro(toLong(row, IDX_ID_TIPO_SEGURO))
                            .nombre_tipo_seguro(toStr(row, IDX_NOMBRE_TIPO_SEGURO))
                            .producto_isol(toStr(row, IDX_PRODUCTO_ISOL))
                            .estado_tipo_seguro(toStr(row, IDX_ESTADO_TIPO_SEGURO))
                            .fecha_creacion(toStr(row, IDX_FECHA_CREACION))
                            .usuario_creacion(toStr(row, IDX_USUARIO_CREACION))
                            .fecha_modificacion(toStr(row, IDX_FECHA_MODIFICACION))
                            .usuario_modificacion(toStr(row, IDX_USUARIO_MODIFICACION))
                            .build();
                    items.add(item);
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListaProductosResponseDto resp = new ListaProductosResponseDto();
            resp.setTipoSeguros(items);             // nunca null → lista vacía si no hubo filas
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcEstadoCreacion);

            // PMD FIX: AvoidLiteralsInIfCondition – usamos constante
            if (ESTADO_OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(HTTP_OK);
                resp.setMensaje(ESTADO_OK);
            } else {
                resp.setCodigo(HTTP_BAD_REQUEST);
                resp.setMensaje(vcEstadoCreacion != null && !vcEstadoCreacion.isBlank() ? vcEstadoCreacion : ERR_SP);
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTA_PRODUCTOS_ERR, ex);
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

    /**
     * PMD FIX: AvoidCatchingGenericException – capturar la excepción específica.
     */
    private static Long parseLongSafe(final String s) {
        try {
            return (s == null || s.isBlank()) ? null : Long.parseLong(s);
        } catch (NumberFormatException e) { // específico
            return null;
        }
    }

    /**
     * PMD FIX: AvoidMagicNumbers – usar MASK_TAIL en lugar de 4 literal.
     */
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= MASK_TAIL ? "***" : ("***" + s.substring(s.length() - MASK_TAIL));
    }

    /**
     * PMD FIX: AvoidMagicNumbers – usar LOG_MSG_MAX en lugar de 300 literal.
     */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
    }
}
