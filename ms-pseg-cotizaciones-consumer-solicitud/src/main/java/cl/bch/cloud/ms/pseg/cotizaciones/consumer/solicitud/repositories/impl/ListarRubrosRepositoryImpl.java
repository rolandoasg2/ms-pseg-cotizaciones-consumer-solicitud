package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarRubrosItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarRubrosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarRubrosRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPListaRubros.
 * OUT: p_cursor (REF CURSOR), vcEstado, vcEstadoCreacion.
 * Normaliza (codigo/mensaje) según vcEstado.
 */
@Repository
public class ListarRubrosRepositoryImpl implements ListarRubrosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarRubrosRepositoryImpl.class);

    private static final String SP_NAME            = "pcseSPListaRubros";
    // OUT
    private static final String P_CURSOR           = "p_cursor";
    private static final String VC_ESTADO          = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";
    // PMD FIX: AvoidLiteralsInIfCondition - evitar "OK" literal en if
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";    
    
    // PMD FIX: AvoidMagicNumbers → no literales sueltos en helpers
    private static final int LOG_MSG_MAX = 300;

    // Índices del REF CURSOR (respetando el orden del SP)
    private static final int IDX_ID_RUBRO            = 0;
    private static final int IDX_NOMBRE_RUBRO        = 1;
    private static final int IDX_ESTADO_RUBRO        = 2;
    private static final int IDX_FECHA_CREACION      = 3;
    private static final int IDX_USUARIO_CREACION    = 4;
    private static final int IDX_FECHA_MODIFICACION  = 5;
    private static final int IDX_USUARIO_MODIFICACION= 6;

    @PersistenceContext
    private EntityManager em;

    /** PMD FIX: AtLeastOneConstructor */
    public ListarRubrosRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarRubrosResponseDto listar() throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_CURSOR,            void.class,   ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO,          String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.execute();

            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList(); // el provider materializa el cursor
            final List<ListarRubrosItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] r : rows) {
                    final ListarRubrosItemDto it = ListarRubrosItemDto.builder()
                            .idRubro            (toLong(r, IDX_ID_RUBRO))
                            .nombreRubro        (toStr (r, IDX_NOMBRE_RUBRO))
                            .estadoRubro        (toStr (r, IDX_ESTADO_RUBRO))
                            .fechaCreacion      (toStr (r, IDX_FECHA_CREACION))
                            .usuarioCreacion    (toStr (r, IDX_USUARIO_CREACION))
                            .fechaModificacion  (toStr (r, IDX_FECHA_MODIFICACION))
                            .usuarioModificacion(toStr (r, IDX_USUARIO_MODIFICACION))
                            .build();
                    items.add(it); // orden de inserción = orden del SP
                }
            }

            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarRubrosResponseDto resp = new ListarRubrosResponseDto();
            resp.setRubros(items); // PMD OK: nunca null; si no hubo rows queda lista vacía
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
            LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
            throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTA_RUBROS_ERR, ex);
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

    /** PMD FIX: AvoidCatchingGenericException → capturar NumberFormatException */
    private static Long parseLongSafe(final String s) {
        try {
            return (s == null || s.isBlank()) ? null : Long.parseLong(s);
        } catch (NumberFormatException e) { // PMD FIX
            return null;
        }
    }

    /** PMD FIX: AvoidMagicNumbers → usar LOG_MSG_MAX en lugar de 300 literal */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > LOG_MSG_MAX ? t.substring(0, LOG_MSG_MAX) + "…" : t;
    }
}
