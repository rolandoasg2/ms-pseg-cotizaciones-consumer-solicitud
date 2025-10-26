package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para pcseSPEnviarSolicitudCoordinador.
 * Debe respetar EXACTAMENTE los nombres de los parámetros del SP.
 */
public class EnviarSolicitudCoordinadoRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotBlank
    @Size(max = 50)
    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public String getP_id_usuario() { return p_id_usuario; }
    public void setP_id_usuario(String p_id_usuario) { this.p_id_usuario = p_id_usuario; }
}
