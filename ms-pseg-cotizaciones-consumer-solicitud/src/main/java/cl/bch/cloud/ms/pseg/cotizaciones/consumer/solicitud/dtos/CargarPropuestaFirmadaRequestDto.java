package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request DTO que mapea 1:1 los parámetros del SP pcseSPCargarPropuestaFirmada.
 */
@JsonPropertyOrder({
        "p_id_solicitud",
        "p_id_usuario",
        "p_tipo_usuario",
        "p_id_propuesta_firmada",
        "p_ruta_propuesta_firmada"
})
public class CargarPropuestaFirmadaRequestDto {

    @JsonProperty("p_id_solicitud")
    @NotNull
    private Long p_id_solicitud;

    @JsonProperty("p_id_usuario")
    @NotBlank
    private String p_id_usuario;

    @JsonProperty("p_tipo_usuario")
    @NotBlank
    private String p_tipo_usuario; // 'E' | 'C' | 'S'

    @JsonProperty("p_id_propuesta_firmada")
    @NotBlank
    private String p_id_propuesta_firmada;

    @JsonProperty("p_ruta_propuesta_firmada")
    @NotBlank
    private String p_ruta_propuesta_firmada;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(final Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public String getP_id_usuario() { return p_id_usuario; }
    public void setP_id_usuario(final String p_id_usuario) { this.p_id_usuario = p_id_usuario; }

    public String getP_tipo_usuario() { return p_tipo_usuario; }
    public void setP_tipo_usuario(final String p_tipo_usuario) { this.p_tipo_usuario = p_tipo_usuario; }

    public String getP_id_propuesta_firmada() { return p_id_propuesta_firmada; }
    public void setP_id_propuesta_firmada(final String p_id_propuesta_firmada) { this.p_id_propuesta_firmada = p_id_propuesta_firmada; }

    public String getP_ruta_propuesta_firmada() { return p_ruta_propuesta_firmada; }
    public void setP_ruta_propuesta_firmada(final String p_ruta_propuesta_firmada) { this.p_ruta_propuesta_firmada = p_ruta_propuesta_firmada; }

    @Override
    public String toString() {
        return "CargarPropuestaFirmadaRequestDto{" +
                "p_id_solicitud=" + p_id_solicitud +
                ", p_id_usuario='***'" +
                ", p_tipo_usuario='" + p_tipo_usuario + '\'' +
                ", p_id_propuesta_firmada='" + p_id_propuesta_firmada + '\'' +
                ", p_ruta_propuesta_firmada='" + p_ruta_propuesta_firmada + '\'' +
                '}';
    }
}
