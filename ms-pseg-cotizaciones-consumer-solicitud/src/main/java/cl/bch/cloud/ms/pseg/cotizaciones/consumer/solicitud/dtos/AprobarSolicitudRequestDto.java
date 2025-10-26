package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request para pcseSPAprobarSolicitud.
 * Orden exacto (como el SP):
 *   1) p_id_solicitud
 *   2) p_id_usuario
 */
@JsonPropertyOrder({ "p_id_solicitud", "p_id_usuario" })
public class AprobarSolicitudRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    // Getters/Setters
    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public String getP_id_usuario() { return p_id_usuario; }
    public void setP_id_usuario(String p_id_usuario) { this.p_id_usuario = p_id_usuario; }
}
