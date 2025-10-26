package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de entrada 1:1 con pcseSPConsultaDocumentos.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConsultaDocumentosRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long v) { this.p_id_solicitud = v; }
}
