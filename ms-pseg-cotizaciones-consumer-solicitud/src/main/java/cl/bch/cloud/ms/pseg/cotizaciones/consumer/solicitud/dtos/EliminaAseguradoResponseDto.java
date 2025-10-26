package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "codigo", "mensaje", "vcEstado", "vcEstadoCreacion" })
public class EliminaAseguradoResponseDto {

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

    public int getCodigo() { return codigo; }
    public void setCodigo(int v) { this.codigo = v; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String v) { this.mensaje = v; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String v) { this.vcEstado = v; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String v) { this.vcEstadoCreacion = v; }
}
