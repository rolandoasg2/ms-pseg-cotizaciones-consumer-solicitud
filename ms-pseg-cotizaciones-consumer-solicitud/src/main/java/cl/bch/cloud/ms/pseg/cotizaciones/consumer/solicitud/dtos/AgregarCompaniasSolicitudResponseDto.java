package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Respuesta estándar: {codigo, mensaje, vcEstado, vcEstadoCreacion}
 * El RepositoryImpl normaliza codigo/mensaje en base a vcEstado.
 */

@JsonPropertyOrder({ "codigo", "mensaje", "vcEstado", "vcEstadoCreacion" })
public class AgregarCompaniasSolicitudResponseDto {

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
