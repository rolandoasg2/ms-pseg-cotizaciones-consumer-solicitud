package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** DTO de entrada 1:1 con pcseSPModificarCompaniasSolicitud. */
public class ModificarCompaniasSolicitudRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotNull
    @JsonProperty("p_id_compania_seguro")
    private Long p_id_compania_seguro;

    @NotBlank
    @JsonProperty("p_detalle_solicitud_cotizacion")
    private String p_detalle_solicitud_cotizacion;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    @NotBlank
    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public Long getP_id_compania_seguro() { return p_id_compania_seguro; }
    public void setP_id_compania_seguro(Long p_id_compania_seguro) { this.p_id_compania_seguro = p_id_compania_seguro; }

    public String getP_detalle_solicitud_cotizacion() { return p_detalle_solicitud_cotizacion; }
    public void setP_detalle_solicitud_cotizacion(String v) { this.p_detalle_solicitud_cotizacion = v; }

    public String getP_id_usuario() { return p_id_usuario; }
    public void setP_id_usuario(String p_id_usuario) { this.p_id_usuario = p_id_usuario; }

    public String getP_tipo_usuario() { return p_tipo_usuario; }
    public void setP_tipo_usuario(String p_tipo_usuario) { this.p_tipo_usuario = p_tipo_usuario; }
}
