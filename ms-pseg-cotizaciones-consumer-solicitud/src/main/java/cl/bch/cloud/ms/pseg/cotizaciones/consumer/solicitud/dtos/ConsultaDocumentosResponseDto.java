package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.List;

/**
 * Respuesta para pcseSPConsultaDocumentos.
 * Orden de salida:
 *   1) codigo
 *   2) mensaje
 *   3) p_cursor
 *   4) vcEstado
 *   5) vcEstadoCreacion
 */

@JsonPropertyOrder({ "codigo", "mensaje", "p_cursor", "vcEstado", "vcEstadoCreacion" })
public class ConsultaDocumentosResponseDto {

    // === Campos estándar de la envoltura ===
    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    // === OUT del SP ===
    @JsonProperty("p_cursor")
    private List<ConsultaDocumentosItemDto> p_cursor;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

    // Getters/Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public List<ConsultaDocumentosItemDto> getP_cursor() { return p_cursor; }
    public void setP_cursor(List<ConsultaDocumentosItemDto> p_cursor) { this.p_cursor = p_cursor; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
