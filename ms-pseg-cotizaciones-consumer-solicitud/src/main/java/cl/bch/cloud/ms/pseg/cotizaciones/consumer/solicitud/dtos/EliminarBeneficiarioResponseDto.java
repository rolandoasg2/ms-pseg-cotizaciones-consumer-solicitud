package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Respuesta estándar del arquetipo.
 * En éxito (200): codigo=200, mensaje="OK", estado="OK", estado_creacion="OK".
 */
@JsonInclude(JsonInclude.Include.ALWAYS)
public class EliminarBeneficiarioResponseDto {

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    // Mapeo a nombres del SP, pero se exponen como "estado" y "estado_creacion"
    @JsonProperty("estado")
    private String vcEstado;

    @JsonProperty("estado_creacion")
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
