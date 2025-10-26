package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public class ListarCompaniasContactadasRequestDto {

	
	//@NotNull en p_id_solicitud (o lo que corresponda), para que el @Valid realmente actue.
    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }
}
