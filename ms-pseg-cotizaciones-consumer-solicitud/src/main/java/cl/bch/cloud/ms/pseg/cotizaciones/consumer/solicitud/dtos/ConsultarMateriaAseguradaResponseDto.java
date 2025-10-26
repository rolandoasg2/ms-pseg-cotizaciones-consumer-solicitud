package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

/**
 * Response de /consultarMateriaAsegurada
 * - Campos iguales al contrato del SP: p_cursor, vcEstado, vcEstadoCreacion.
 */
@JsonPropertyOrder({ "codigo", "mensaje", "p_cursor", "vcEstado", "vcEstadoCreacion" })
public class ConsultarMateriaAseguradaResponseDto {

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

    /** Lista de filas devueltas por el cursor del SP. */
    @JsonProperty("p_cursor")
    private List<ConsultarMateriaAseguradaItemDto> p_cursor;

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }

    public List<ConsultarMateriaAseguradaItemDto> getP_cursor() { return p_cursor; }
    public void setP_cursor(List<ConsultarMateriaAseguradaItemDto> p_cursor) { this.p_cursor = p_cursor; }
}
