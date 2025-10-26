package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Respuesta de /listarSolicitudes. Los nombres de campos siguen el SP.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListarSolicitudesResponseDto {

    private int codigo;
    private String mensaje;

    @JsonProperty("p_cursor")
    private List<ListarSolicitudesItemDto> p_cursor;

    @JsonProperty("p_EnProceso")
    private Integer p_EnProceso;

    @JsonProperty("p_EsperandoRespuesta")
    private Integer p_EsperandoRespuesta;

    @JsonProperty("p_Aprobadas")
    private Integer p_Aprobadas;

    @JsonProperty("p_ConObservaciones")
    private Integer p_ConObservaciones;

    private String vcEstado;
    private String vcEstadoCreacion;

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public List<ListarSolicitudesItemDto> getP_cursor() { return p_cursor; }
    public void setP_cursor(List<ListarSolicitudesItemDto> p_cursor) { this.p_cursor = p_cursor; }

    public Integer getP_EnProceso() { return p_EnProceso; }
    public void setP_EnProceso(Integer p_EnProceso) { this.p_EnProceso = p_EnProceso; }

    public Integer getP_EsperandoRespuesta() { return p_EsperandoRespuesta; }
    public void setP_EsperandoRespuesta(Integer p_EsperandoRespuesta) { this.p_EsperandoRespuesta = p_EsperandoRespuesta; }

    public Integer getP_Aprobadas() { return p_Aprobadas; }
    public void setP_Aprobadas(Integer p_Aprobadas) { this.p_Aprobadas = p_Aprobadas; }

    public Integer getP_ConObservaciones() { return p_ConObservaciones; }
    public void setP_ConObservaciones(Integer p_ConObservaciones) { this.p_ConObservaciones = p_ConObservaciones; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
