package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de entrada para pcseSPIngresarDocumentos.
 * Nombres EXACTOS de parámetros del SP.
 */
public class IngresarDocumentoRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotBlank
    @JsonProperty("p_id_documento_adjunto")
    private String p_id_documento_adjunto; // Nombre del documento (ej: "Carta Gantt")

    @NotBlank
    @JsonProperty("p_documento_principal")
    private String p_documento_principal; // "Requerido" / "Opcional"

    @NotBlank
    @JsonProperty("p_ruta_documento_origen")
    private String p_ruta_documento_origen;

    @NotBlank
    @JsonProperty("p_ruta_documento_destino")
    private String p_ruta_documento_destino;

    // String ISO-8601 (yyyy-MM-dd o yyyy-MM-dd'T'HH:mm:ssXXX). Se parsea en el Repository.
    @NotBlank
    @JsonProperty("p_fecha_creacion")
    private String p_fecha_creacion;

    @NotBlank
    @JsonProperty("p_usuario_creacion")
    private String p_usuario_creacion;

    // ===== Getters/Setters =====
    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public String getP_id_documento_adjunto() { return p_id_documento_adjunto; }
    public void setP_id_documento_adjunto(String p_id_documento_adjunto) { this.p_id_documento_adjunto = p_id_documento_adjunto; }

    public String getP_documento_principal() { return p_documento_principal; }
    public void setP_documento_principal(String p_documento_principal) { this.p_documento_principal = p_documento_principal; }

    public String getP_ruta_documento_origen() { return p_ruta_documento_origen; }
    public void setP_ruta_documento_origen(String p_ruta_documento_origen) { this.p_ruta_documento_origen = p_ruta_documento_origen; }

    public String getP_ruta_documento_destino() { return p_ruta_documento_destino; }
    public void setP_ruta_documento_destino(String p_ruta_documento_destino) { this.p_ruta_documento_destino = p_ruta_documento_destino; }

    public String getP_fecha_creacion() { return p_fecha_creacion; }
    public void setP_fecha_creacion(String p_fecha_creacion) { this.p_fecha_creacion = p_fecha_creacion; }

    public String getP_usuario_creacion() { return p_usuario_creacion; }
    public void setP_usuario_creacion(String p_usuario_creacion) { this.p_usuario_creacion = p_usuario_creacion; }
}
