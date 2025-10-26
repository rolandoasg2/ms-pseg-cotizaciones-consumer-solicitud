package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesPenItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesProFirItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesProGenItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesRecItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarGestionCotizacionesRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ListarGestionCotizacionesRepositoryImpl implements ListarGestionCotizacionesRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarGestionCotizacionesRepositoryImpl.class);

    // ==================== SP y parámetros ====================
    // PMD FIX: AvoidDuplicateLiterals - centralizamos nombres de SP y parámetros
    private static final String SP_NAME = "pcseSPListarGestionCotizaciones";
    // IN
    private static final String P_ID_USUARIO = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";
    // OUT (REF CURSOR)
    private static final String PS_CURSOR_REC     = "ps_cursorRec";
    private static final String PS_CURSOR_PEN     = "ps_cursorPen";
    private static final String PS_CURSOR_PRO_GEN = "ps_cursorProGen";
    private static final String PS_CURSOR_PRO_FIR = "ps_cursorProFir";
    // OUT (contadores)
    private static final String P_NRO_COTIZ_REG = "p_nro_cotiz_reg";
    private static final String P_NRO_PROP_PEND = "p_nro_prop_pend";
    private static final String P_NRO_PROP_GENE = "p_nro_prop_gene";
    private static final String P_NRO_PROP_FIRM = "p_nro_prop_firm";
    // OUT (estado)
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // PMD FIX: AvoidLiteralsInIfCondition - evitar "OK" literal en if
    private static final String ESTADO_OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    // PMD FIX: AvoidDuplicateLiterals - columnas usadas repetidamente
    private static final String COL_ID_SOLICITUD       = "p_id_Solicitud";
    private static final String COL_RUT_CONTRATANTE    = "p_rut_contratante";
    private static final String COL_NOMBRE_CONTRATANTE = "p_nombre_contratante";
    private static final String COL_ID_RUBRO           = "p_idrubro";
    private static final String COL_NOMBRE_RUBRO       = "p_nombre_rubro";
    private static final String COL_ID_TIPO_SEGURO     = "p_id_tipo_seguro";
    private static final String COL_NOMBRE_TIPO_SEGURO = "p_nombre_tipo_seguro";
    private static final String COL_FECHA_CREACION     = "p_fecha_creacion";
    private static final String COL_SLA                = "p_sla";

    @PersistenceContext
    private EntityManager em;

    /**
     * Constructor por defecto requerido por el contenedor/proxy.
     * PMD FIX: UncommentedEmptyConstructor – documentamos el constructor vacío.
     */
    public ListarGestionCotizacionesRepositoryImpl() {
        // Intencionalmente vacío
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, readOnly = true)
    public ListarGestionCotizacionesResponseDto listar(final ListarGestionCotizacionesRequestDto req)
            throws PlataformaBaseException {
        try {
            LOGGER.info("Invocando {} (usuario=***{}, tipo={})",
                    SP_NAME, tail(req.getP_id_usuario(), 4), req.getP_tipo_usuario());

            // Invocación JPA: StoredProcedureQuery + REF_CURSOR (patrón corporativo)
            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    // OUT cursors
                    .registerStoredProcedureParameter(PS_CURSOR_REC,     void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(PS_CURSOR_PEN,     void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(PS_CURSOR_PRO_GEN, void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(PS_CURSOR_PRO_FIR, void.class, ParameterMode.REF_CURSOR)
                    // OUT contadores (driver puede entregar BigDecimal/Integer → convertimos luego)
                 // ✅ BIEN (Oracle NUMBER → BigDecimal)
                    .registerStoredProcedureParameter(P_NRO_COTIZ_REG, java.math.BigDecimal.class, ParameterMode.OUT)  // PMD/BUG FIX
                    .registerStoredProcedureParameter(P_NRO_PROP_PEND, java.math.BigDecimal.class, ParameterMode.OUT)  // PMD/BUG FIX
                    .registerStoredProcedureParameter(P_NRO_PROP_GENE, java.math.BigDecimal.class, ParameterMode.OUT)  // PMD/BUG FIX
                    .registerStoredProcedureParameter(P_NRO_PROP_FIRM, java.math.BigDecimal.class, ParameterMode.OUT)  // PMD/BUG FIX

                    // OUT estado
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_USUARIO, req.getP_id_usuario());
            sp.setParameter(P_TIPO_USUARIO, req.getP_tipo_usuario());

            sp.execute();

            // ===== cursores (como ResultSet) =====
            final ResultSet rsRec    = (ResultSet) sp.getOutputParameterValue(PS_CURSOR_REC);
            final ResultSet rsPen    = (ResultSet) sp.getOutputParameterValue(PS_CURSOR_PEN);
            final ResultSet rsProGen = (ResultSet) sp.getOutputParameterValue(PS_CURSOR_PRO_GEN);
            final ResultSet rsProFir = (ResultSet) sp.getOutputParameterValue(PS_CURSOR_PRO_FIR);

            // PMD FIX: CloseResource – cerramos cada cursor con try-with-resources
            final List<ListarGestionCotizacionesRecItemDto> recList = new ArrayList<>();
            if (rsRec != null) {
                try (rsRec) {
                    while (rsRec.next()) {
                        final ListarGestionCotizacionesRecItemDto row = new ListarGestionCotizacionesRecItemDto();

                        // Campos confirmados en tus DTOs (no invocamos setters inexistentes)
                        row.setIdSolicitud(getLong(rsRec, COL_ID_SOLICITUD));
                        row.setRutContratante(getString(rsRec, COL_RUT_CONTRATANTE));
                        row.setNombreContratante(getString(rsRec, COL_NOMBRE_CONTRATANTE));
                        row.setIdRubro(getLong(rsRec, COL_ID_RUBRO));
                        row.setNombreRubro(getString(rsRec, COL_NOMBRE_RUBRO));
                        row.setIdTipoSeguro(getLong(rsRec, COL_ID_TIPO_SEGURO));
                        row.setNombreTipoSeguro(getString(rsRec, COL_NOMBRE_TIPO_SEGURO));
                        // TYPE FIX: tu DTO espera String (no LocalDateTime)
                        row.setFechaCreacion(fmtTs(rsRec, COL_FECHA_CREACION)); // PMD/TIPO: String

                        // Nota: evitamos setters que reportaste como inexistentes (persona/riesgo/cotización anidada)
                        recList.add(row);
                    }
                }
            }

            final List<ListarGestionCotizacionesPenItemDto> penList = new ArrayList<>();
            if (rsPen != null) {
                try (rsPen) {
                    while (rsPen.next()) {
                        final ListarGestionCotizacionesPenItemDto row = new ListarGestionCotizacionesPenItemDto();
                        row.setSla(getString(rsPen, COL_SLA));
                        row.setIdSolicitud(getLong(rsPen, COL_ID_SOLICITUD));
                        row.setRutContratante(getString(rsPen, COL_RUT_CONTRATANTE));
                        row.setNombreContratante(getString(rsPen, COL_NOMBRE_CONTRATANTE));
                        row.setIdRubro(getLong(rsPen, COL_ID_RUBRO));
                        row.setNombreRubro(getString(rsPen, COL_NOMBRE_RUBRO));
                        row.setIdTipoSeguro(getLong(rsPen, COL_ID_TIPO_SEGURO));
                        row.setNombreTipoSeguro(getString(rsPen, COL_NOMBRE_TIPO_SEGURO));
                        // En este DTO suele ser LocalDateTime; mantenemos su tipo original
                        row.setFechaCreacion(toLocalDateTime(rsPen.getTimestamp(COL_FECHA_CREACION)));
                        penList.add(row);
                    }
                }
            }

            final List<ListarGestionCotizacionesProGenItemDto> genList = new ArrayList<>();
            if (rsProGen != null) {
                try (rsProGen) {
                    while (rsProGen.next()) {
                        final ListarGestionCotizacionesProGenItemDto row = new ListarGestionCotizacionesProGenItemDto();
                        row.setSla(getString(rsProGen, COL_SLA));
                        row.setIdSolicitud(getLong(rsProGen, COL_ID_SOLICITUD));
                        row.setRutContratante(getString(rsProGen, COL_RUT_CONTRATANTE));
                        row.setNombreContratante(getString(rsProGen, COL_NOMBRE_CONTRATANTE));
                        row.setIdRubro(getLong(rsProGen, COL_ID_RUBRO));
                        row.setNombreRubro(getString(rsProGen, COL_NOMBRE_RUBRO));
                        row.setIdTipoSeguro(getLong(rsProGen, COL_ID_TIPO_SEGURO));
                        row.setNombreTipoSeguro(getString(rsProGen, COL_NOMBRE_TIPO_SEGURO));
                        row.setFechaCreacion(toLocalDateTime(rsProGen.getTimestamp(COL_FECHA_CREACION)));
                        genList.add(row);
                    }
                }
            }

            final List<ListarGestionCotizacionesProFirItemDto> firList = new ArrayList<>();
            if (rsProFir != null) {
                try (rsProFir) { // este era el leak que marcaba PMD
                    while (rsProFir.next()) {
                        final ListarGestionCotizacionesProFirItemDto row = new ListarGestionCotizacionesProFirItemDto();
                        row.setSla(getString(rsProFir, COL_SLA));
                        row.setIdSolicitud(getLong(rsProFir, COL_ID_SOLICITUD));
                        row.setRutContratante(getString(rsProFir, COL_RUT_CONTRATANTE));
                        row.setNombreContratante(getString(rsProFir, COL_NOMBRE_CONTRATANTE));
                        row.setIdRubro(getLong(rsProFir, COL_ID_RUBRO));
                        row.setNombreRubro(getString(rsProFir, COL_NOMBRE_RUBRO));
                        row.setIdTipoSeguro(getLong(rsProFir, COL_ID_TIPO_SEGURO));
                        row.setNombreTipoSeguro(getString(rsProFir, COL_NOMBRE_TIPO_SEGURO));
                        row.setFechaCreacion(toLocalDateTime(rsProFir.getTimestamp(COL_FECHA_CREACION)));
                        firList.add(row);
                    }
                }
            }

            // contadores / estado
            final Integer pNroCotizReg = numberToInt(sp.getOutputParameterValue(P_NRO_COTIZ_REG));
            final Integer pNroPropPend = numberToInt(sp.getOutputParameterValue(P_NRO_PROP_PEND));
            final Integer pNroPropGene = numberToInt(sp.getOutputParameterValue(P_NRO_PROP_GENE));
            final Integer pNroPropFirm = numberToInt(sp.getOutputParameterValue(P_NRO_PROP_FIRM));
            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcEstadoCreacion = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ListarGestionCotizacionesResponseDto resp = new ListarGestionCotizacionesResponseDto();
            resp.setPsCursorRec(recList);
            resp.setPsCursorPen(penList);
            resp.setPsCursorProGen(genList);
            resp.setPsCursorProFir(firList);

            resp.setPNroCotizReg(pNroCotizReg);
            resp.setPNroPropPend(pNroPropPend);
            resp.setPNroPropGene(pNroPropGene);
            resp.setPNroPropFirm(pNroPropFirm);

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
	        throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_LISTAR_GESTION_COT_ERR, ex);
	    }
        
    }

    // ================= helpers =================
    private static String tail(final String v, final int n) {
        if (v == null || v.length() <= n) return v;
        return v.substring(v.length() - n);
    }

    private static String getString(final ResultSet rs, final String col) throws SQLException {
        final Object o = rs.getObject(col);
        return (o == null) ? null : o.toString();
    }

    private static Long getLong(final ResultSet rs, final String col) throws SQLException {
        final Object o = rs.getObject(col);
        if (o == null) return null;
        if (o instanceof Number n) return n.longValue();
        try { return Long.parseLong(o.toString()); } catch (Exception e) { return null; }
    }

    private static Integer numberToInt(final Object o) {
        if (o == null) return null;
        if (o instanceof Integer i) return i;
        if (o instanceof Number n) return n.intValue();
        try { return Integer.parseInt(o.toString()); } catch (Exception ignore) { return null; }
    }

    private static LocalDateTime toLocalDateTime(final Timestamp ts) {
        return ts == null ? null : ts.toLocalDateTime();
    }

    private static String fmtTs(final ResultSet rs, final String col) throws SQLException {
        final Timestamp ts = rs.getTimestamp(col);
        return ts == null ? null : ts.toLocalDateTime().toString();
    }
    
    
    /**
     * Sanitiza un mensaje para evitar log forging/inyección.
     * @param m Mensaje a sanitizar.
     * @return Mensaje sanitizado, limitado a 300 caracteres.
     */
    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
        }
    
}
