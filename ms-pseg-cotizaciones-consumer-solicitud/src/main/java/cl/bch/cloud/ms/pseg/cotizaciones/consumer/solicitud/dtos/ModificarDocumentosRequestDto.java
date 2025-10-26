package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

/**
 * DTO de entrada 1:1 con pcseSPModificarDocumentos.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModificarDocumentosRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotNull
    @JsonProperty("p_corr_documento")
    private Long p_corr_documento;

    @NotBlank
    @JsonProperty("p_id_documento_adjunto")
    private String p_id_documento_adjunto;

    @NotBlank
    @JsonProperty("p_documento_principal")
    private String p_documento_principal; // se usará solo el primer carácter

    @JsonProperty("p_ruta_documento_origen")
    private String p_ruta_documento_origen;

    @JsonProperty("p_ruta_documento_destino")
    private String p_ruta_documento_destino;

    @NotNull
    @JsonProperty("p_fecha_modificacion")
    private OffsetDateTime p_fecha_modificacion;

    @NotBlank
    @JsonProperty("p_usuario_modificacion")
    private String p_usuario_modificacion;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public Long getP_corr_documento() { return p_corr_documento; }
    public void setP_corr_documento(Long p_corr_documento) { this.p_corr_documento = p_corr_documento; }

    public String getP_id_documento_adjunto() { return p_id_documento_adjunto; }
    public void setP_id_documento_adjunto(String p_id_documento_adjunto) { this.p_id_documento_adjunto = p_id_documento_adjunto; }

    public String getP_documento_principal() { return p_documento_principal; }
    public void setP_documento_principal(String p_documento_principal) { this.p_documento_principal = p_documento_principal; }

    public String getP_ruta_documento_origen() { return p_ruta_documento_origen; }
    public void setP_ruta_documento_origen(String p_ruta_documento_origen) { this.p_ruta_documento_origen = p_ruta_documento_origen; }

    public String getP_ruta_documento_destino() { return p_ruta_documento_destino; }
    public void setP_ruta_documento_destino(String p_ruta_documento_destino) { this.p_ruta_documento_destino = p_ruta_documento_destino; }

    public OffsetDateTime getP_fecha_modificacion() { return p_fecha_modificacion; }
    public void setP_fecha_modificacion(OffsetDateTime p_fecha_modificacion) { this.p_fecha_modificacion = p_fecha_modificacion; }

    public String getP_usuario_modificacion() { return p_usuario_modificacion; }
    public void setP_usuario_modificacion(String p_usuario_modificacion) { this.p_usuario_modificacion = p_usuario_modificacion; }
}
