package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

/**
 * Item del cursor p_cursor (pcseTDocumentosAdjuntos).
 * Tipos alineados a la tabla:
 *  - id_documento_adjunto: VARCHAR2(100) -> String
 *  - corr_documento: NUMBER -> Long
 *  - documento_principal: CHAR(1) -> String
 *  - fechas: DATE -> OffsetDateTime
 */
@JsonInclude(JsonInclude.Include.ALWAYS)
public class ConsultaDocumentosItemDto {

    @JsonProperty("id_documento_adjunto")
    private String id_documento_adjunto;

    @JsonProperty("corr_documento")
    private Long corr_documento;

    @JsonProperty("documento_principal")
    private String documento_principal;

    @JsonProperty("ruta_documento_origen")
    private String ruta_documento_origen;

    @JsonProperty("ruta_documento_destino")
    private String ruta_documento_destino;

    @JsonProperty("fecha_creacion")
    private OffsetDateTime fecha_creacion;

    @JsonProperty("usuario_creacion")
    private String usuario_creacion;

    @JsonProperty("fecha_modificacion")
    private OffsetDateTime fecha_modificacion;

    @JsonProperty("usuario_modificacion")
    private String usuario_modificacion;

    public String getId_documento_adjunto() { return id_documento_adjunto; }
    public void setId_documento_adjunto(String v) { this.id_documento_adjunto = v; }

    public Long getCorr_documento() { return corr_documento; }
    public void setCorr_documento(Long v) { this.corr_documento = v; }

    public String getDocumento_principal() { return documento_principal; }
    public void setDocumento_principal(String v) { this.documento_principal = v; }

    public String getRuta_documento_origen() { return ruta_documento_origen; }
    public void setRuta_documento_origen(String v) { this.ruta_documento_origen = v; }

    public String getRuta_documento_destino() { return ruta_documento_destino; }
    public void setRuta_documento_destino(String v) { this.ruta_documento_destino = v; }

    public OffsetDateTime getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(OffsetDateTime v) { this.fecha_creacion = v; }

    public String getUsuario_creacion() { return usuario_creacion; }
    public void setUsuario_creacion(String v) { this.usuario_creacion = v; }

    public OffsetDateTime getFecha_modificacion() { return fecha_modificacion; }
    public void setFecha_modificacion(OffsetDateTime v) { this.fecha_modificacion = v; }

    public String getUsuario_modificacion() { return usuario_modificacion; }
    public void setUsuario_modificacion(String v) { this.usuario_modificacion = v; }
}
