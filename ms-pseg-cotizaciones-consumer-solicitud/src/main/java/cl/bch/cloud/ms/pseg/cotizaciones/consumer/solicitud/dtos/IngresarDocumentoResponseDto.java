package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Orden de salida (JSON):
 *   1) codigo
 *   2) mensaje
 *   3) p_corr_documento
 *   4) vcEstado
 *   5) vcEstadoCreacion
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "codigo", "mensaje", "p_corr_documento", "vcEstado", "vcEstadoCreacion" })
public class IngresarDocumentoResponseDto {

    private int codigo;
    private String mensaje;

    @JsonProperty("p_corr_documento")
    private Long p_corr_documento; // NUEVO OUT del SP

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

    // ===== Getters/Setters =====
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public Long getP_corr_documento() { return p_corr_documento; }
    public void setP_corr_documento(Long p_corr_documento) { this.p_corr_documento = p_corr_documento; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
