/*
 * ============================================================================
 * Proyecto   : ms-pseg-cotizaciones-mantenedor
 * Módulo     : Cotizaciones - Consultar Materia Asegurada
 * Autor      : ChatGPT (asistente)
 * Descripción: Clases del endpoint /consultarMateriaAsegurada
 * Normas/arquetipo:
 *   - Logging con SLF4J (sin exponer datos sensibles ni datos personales).
 *   - Manejo de excepciones controlado (sin filtrar stacktrace a la respuesta).
 *   - Validación con Bean Validation (jakarta.validation).
 *   - DTOs con @JsonProperty para respetar nombres exactos del SP.
 *   - Repository -> Service -> Controller (SoC / SOLID).
 *   - Sin dependencias a frameworks de logging distintos a SLF4J.
 *   - Compatible con Spring Boot 3.x (jakarta.*).
 * ============================================================================
 */

package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Request para /consultarMateriaAsegurada
 * Respetando EXACTAMENTE nombres y tipos del SP.
 */
public class ConsultarMateriaAseguradaRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private BigDecimal p_id_solicitud;

    @NotNull
    @JsonProperty("p_id_rubro")
    private BigDecimal p_id_rubro;

    @NotNull
    @JsonProperty("p_id_tipo_seguro")
    private BigDecimal p_id_tipo_seguro;

    public BigDecimal getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(BigDecimal p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public BigDecimal getP_id_rubro() { return p_id_rubro; }
    public void setP_id_rubro(BigDecimal p_id_rubro) { this.p_id_rubro = p_id_rubro; }

    public BigDecimal getP_id_tipo_seguro() { return p_id_tipo_seguro; }
    public void setP_id_tipo_seguro(BigDecimal p_id_tipo_seguro) { this.p_id_tipo_seguro = p_id_tipo_seguro; }
}
