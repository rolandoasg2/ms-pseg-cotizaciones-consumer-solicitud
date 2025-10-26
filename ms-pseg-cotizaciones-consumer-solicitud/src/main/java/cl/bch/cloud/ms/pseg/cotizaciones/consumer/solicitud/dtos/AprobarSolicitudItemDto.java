package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.ALWAYS)
public class AprobarSolicitudItemDto {
    // El SP de aprobación no abre el cursor en su cuerpo actual.
    // Se deja la clase por consistencia con el patrón, en caso de que el cursor se use a futuro.
    @JsonProperty("detalle")
    private String detalle;

    public AprobarSolicitudItemDto() {}
    public AprobarSolicitudItemDto(String detalle) { this.detalle = detalle; }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }
}
