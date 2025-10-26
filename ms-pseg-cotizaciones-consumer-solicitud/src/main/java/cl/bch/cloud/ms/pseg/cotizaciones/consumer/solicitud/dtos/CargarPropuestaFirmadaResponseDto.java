package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Respuesta estándar alineada a otros endpoints.
 * - codigo: 200/400 de negocio
 * - mensaje: "OK" o detalle
 * - vcEstado / vcEstadoCreacion: OUTs del SP
 */
@JsonPropertyOrder({ "codigo", "mensaje", "vcEstado", "vcEstadoCreacion" })
public class CargarPropuestaFirmadaResponseDto {

    private Integer codigo;
    private String  mensaje;
    private String  vcEstado;
    private String  vcEstadoCreacion;

    public Integer getCodigo() { return codigo; }
    public void setCodigo(final Integer codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(final String mensaje) { this.mensaje = mensaje; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(final String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(final String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }

    @Override
    public String toString() {
        return "CargarPropuestaFirmadaResponseDto{" +
                "codigo=" + codigo +
                ", mensaje='" + mensaje + '\'' +
                ", vcEstado='" + vcEstado + '\'' +
                ", vcEstadoCreacion='" + vcEstadoCreacion + '\'' +
                '}';
    }
}
