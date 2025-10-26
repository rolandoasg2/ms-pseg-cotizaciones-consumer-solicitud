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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarBeneficiariosRepository;

import java.sql.Timestamp;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
public class ListarBeneficiariosRepositoryImpl implements ListarBeneficiariosRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarBeneficiariosRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPListarBeneficiarios";

    // IN / OUT (idénticos al SP)
    private static final String P_ID_SOLICITUD     = "p_id_solicitud";
    private static final String P_CURSOR           = "p_cursor";
    private static final String VC_ESTADO          = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    // Formato de timestamp unificado (norma)
    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ListarBeneficiariosResponseDto listar(final Long idSolicitud) throws PlataformaBaseException {

        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {} ({}={})", SP_NAME, P_ID_SOLICITUD, idSolicitud);
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CURSOR,       void.class, ParameterMode.REF_CURSOR)
                    .registerStoredProcedureParameter(VC_ESTADO,      String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, idSolicitud);

            sp.execute();

            // OUTs
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            // Cursor -> lista de DTOs
            @SuppressWarnings("unchecked")
            final List<Object[]> rows = sp.getResultList();

            final List<ListarBeneficiariosItemDto> items = new ArrayList<>();
            if (rows != null) {
                for (Object[] r : rows) {
                    // Orden EXACTO al SELECT del SP:
                    // 0:rut_beneficiario
                    // 1:nombre_razon_social_beneficiario
                    // 2:mail_beneficiario
                    // 3:telefono_beneficiario
                    // 4:region_beneficiario
                    // 5:ciudad_beneficiario
                    // 6:comuna_beneficiario
                    // 7:direccion_beneficiario
                    // 8:numero_dir_beneficiario
                    // 9:departamento_block_beneficiario
                    // 10:casa_beneficiario
                    // 11:fecha_creacion
                    // 12:usuario_creacion
                    // 13:fecha_modificacion
                    // 14:usuario_modificacion

                    final ListarBeneficiariosItemDto it = new ListarBeneficiariosItemDto();
                    it.setRut_beneficiario(valStr(r, 0));
                    it.setNombre_razon_social_beneficiario(valStr(r, 1));
                    it.setMail_beneficiario(valStr(r, 2));
                    it.setTelefono_beneficiario(valStr(r, 3));
                    it.setRegion_beneficiario(valStr(r, 4));
                    it.setCiudad_beneficiario(valStr(r, 5));
                    it.setComuna_beneficiario(valStr(r, 6));
                    it.setDireccion_beneficiario(valStr(r, 7));
                    it.setNumero_dir_beneficiario(valStr(r, 8));
                    it.setDepartamento_block_beneficiario(valStr(r, 9));
                    it.setCasa_beneficiario(valStr(r, 10));
                    it.setFecha_creacion(valTs(r, 11));
                    it.setUsuario_creacion(valStr(r, 12));
                    it.setFecha_modificacion(valTs(r, 13));
                    it.setUsuario_modificacion(valStr(r, 14));
                    items.add(it);
                }
            }

            final ListarBeneficiariosResponseDto resp = new ListarBeneficiariosResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(sanitizeDetalle(vcDetalle));
            resp.setP_cursor(items);

            // Normalización de código/mensaje
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400); // error funcional del SP
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }
            return resp;


	    } catch (Exception ex) {
	        LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
	        throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_LISTAR_BENEFICIARIOS_ERR");
	    }
        
        
        
    }

    // ==== helpers ====

    private static String valStr(Object[] r, int i) {
        final Object v = (r != null && i < r.length) ? r[i] : null;
        return v == null ? null : String.valueOf(v);
    }

    private static String valTs(Object[] r, int i) {
        final Object v = (r != null && i < r.length) ? r[i] : null;
        if (v == null) return null;
        if (v instanceof Timestamp ts) return TS_FMT.format(ts.toInstant());
        if (v instanceof Date d)       return TS_FMT.format(d.toInstant());
        return String.valueOf(v);
    }

    /** Elimina sufijo “ORA-0000: normal, successful completion” si viene pegado. */
    private static String sanitizeDetalle(String d) {
        if (d == null) return null;
        final String s = d.replaceFirst("\\s*ORA-0000:.*$", "").trim();
        return s.isEmpty() ? d : s;
    }
}
