package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

/**
 * Request para pcseSPDevolverSolicitud.
 * Orden de los campos tal cual el SP:
 *   1) p_id_solicitud
 *   2) p_id_usuario
 *   3) p_tipo_usuario
 *   4) p_observacion
 */
@JsonPropertyOrder({ "p_id_solicitud", "p_id_usuario", "p_tipo_usuario", "p_observacion" })
public class DevolverSolicitudRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    /** 'E' (Ejecutivo), 'C' (Coordinador), 'S' (Supervisor) */
    @NotBlank
    @Pattern(regexp = "[ECS]", message = "p_tipo_usuario debe ser E, C o S")
    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario;

    @NotBlank
    @JsonProperty("p_observacion")
    private String p_observacion;

    // Getters/Setters
    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public String getP_id_usuario() { return p_id_usuario; }
    public void setP_id_usuario(String p_id_usuario) { this.p_id_usuario = p_id_usuario; }

    public String getP_tipo_usuario() { return p_tipo_usuario; }
    public void setP_tipo_usuario(String p_tipo_usuario) { this.p_tipo_usuario = p_tipo_usuario; }

    public String getP_observacion() { return p_observacion; }
    public void setP_observacion(String p_observacion) { this.p_observacion = p_observacion; }
}
