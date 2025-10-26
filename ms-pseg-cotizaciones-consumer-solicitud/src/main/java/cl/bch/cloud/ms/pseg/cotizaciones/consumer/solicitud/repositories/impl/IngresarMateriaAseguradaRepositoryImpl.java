package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresarMateriaAseguradaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * RepositoryImpl: invoca pcseSPIngresarMateriaAsegurada
 */
@Repository
public class IngresarMateriaAseguradaRepositoryImpl implements IngresarMateriaAseguradaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarMateriaAseguradaRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPIngresarMateriaAsegurada";

    // IN
    private static final String P_ID_SOLICITUD   = "p_id_solicitud";
    private static final String P_ID_RUBRO       = "p_id_rubro";
    private static final String P_ID_TIPO_SEGURO = "p_id_tipo_seguro";
    private static final String P_JSON           = "p_json";

    // OUT
    private static final String VC_ESTADO        = "vcEstado";
    private static final String VC_ESTADO_CRE    = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public IngresarMateriaAseguradaResponseDto ejecutar(final Long p_id_solicitud,
                                                        final Long p_id_rubro,
                                                        final Long p_id_tipo_seguro,
                                                        final List<IngresarMateriaAseguradaItemDto> items)
            throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} p_id_solicitud={} p_id_rubro={} p_id_tipo_seguro={}",
                        SP_NAME, maskId(p_id_solicitud), maskId(p_id_rubro), maskId(p_id_tipo_seguro));
            }

            final String json = buildJson(items); // { "items": [...] }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOLICITUD,   Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_RUBRO,       Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_TIPO_SEGURO, Long.class,   ParameterMode.IN)
                    .registerStoredProcedureParameter(P_JSON,           String.class, ParameterMode.IN) // String -> CLOB
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,        String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CRE,    String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD,   p_id_solicitud);
            sp.setParameter(P_ID_RUBRO,       p_id_rubro);
            sp.setParameter(P_ID_TIPO_SEGURO, p_id_tipo_seguro);
            sp.setParameter(P_JSON,           json);

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CRE);

            final IngresarMateriaAseguradaResponseDto resp = new IngresarMateriaAseguradaResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización estándar
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }
            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, safe(ex.getMessage()));
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_INGRESAR_MATERIA_ASEGURADA_ERR");
        }
    }

    // ===== Helpers =====

    /** Serializa { "items": [...] } incluyendo claves con null (ALWAYS). */
    private static String buildJson(List<IngresarMateriaAseguradaItemDto> items) throws Exception {
        final ObjectMapper om = new ObjectMapper();
        om.setSerializationInclusion(JsonInclude.Include.ALWAYS);
        return om.writeValueAsString(new Payload(items));
    }

    /** Wrapper para que la raíz sea { "items": [...] } */
    private static final class Payload {
        @JsonProperty("items")
        private final List<IngresarMateriaAseguradaItemDto> items;
        private Payload(List<IngresarMateriaAseguradaItemDto> items) { this.items = items; }
    }

    private static String safe(String v) {
        return v == null ? null : v.replace("\r", " ").replace("\n", " ").trim();
    }
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
