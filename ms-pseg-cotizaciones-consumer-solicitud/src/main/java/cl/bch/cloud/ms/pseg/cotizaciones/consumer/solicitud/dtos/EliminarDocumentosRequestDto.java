package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

/**
 * DTO de request para eliminar documentos.
 * Estandarizado a ISO-8601 con zona: ej. "2025-10-02T12:00:00Z"
 */
public class EliminarDocumentosRequestDto {

    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @JsonProperty("p_corr_documento")
    private Long p_corr_documento;

    // ⇨ Ahora OffsetDateTime para aceptar "Z" u offsets.
    @JsonProperty("p_fecha_modificacion")
    private OffsetDateTime p_fecha_modificacion;

    @JsonProperty("p_usuario_modificacion")
    private String p_usuario_modificacion;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public Long getP_corr_documento() { return p_corr_documento; }
    public void setP_corr_documento(Long p_corr_documento) { this.p_corr_documento = p_corr_documento; }

    public OffsetDateTime getP_fecha_modificacion() { return p_fecha_modificacion; }
    public void setP_fecha_modificacion(OffsetDateTime p_fecha_modificacion) { this.p_fecha_modificacion = p_fecha_modificacion; }

    public String getP_usuario_modificacion() { return p_usuario_modificacion; }
    public void setP_usuario_modificacion(String p_usuario_modificacion) { this.p_usuario_modificacion = p_usuario_modificacion; }
}
