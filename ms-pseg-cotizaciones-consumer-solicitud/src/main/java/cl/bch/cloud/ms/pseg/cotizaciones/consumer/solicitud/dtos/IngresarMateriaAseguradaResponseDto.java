package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;



import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Response DTO estándar BCH.
 */

@JsonPropertyOrder({
        "codigo", "mensaje",
        //"p_id_solicitud"
        //, "p_id_rubro"
       // , "p_id_tipo_seguro",
        "vcEstado", "vcEstadoCreacion"
})
public class IngresarMateriaAseguradaResponseDto {

    private int codigo;          // 200 | 400
    private String mensaje;      // OK | detalle de error negocio

    //@JsonProperty("p_id_solicitud")
    //private Long p_id_solicitud;

    //@JsonProperty("p_id_rubro")
    //private Long p_id_rubro;

    //@JsonProperty("p_id_tipo_seguro")
    //private Long p_id_tipo_seguro;

    private String vcEstado;
    private String vcEstadoCreacion;

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    //public Long getP_id_solicitud() { return p_id_solicitud; }
    //public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }
    //public Long getP_id_rubro() { return p_id_rubro; }
    //public void setP_id_rubro(Long p_id_rubro) { this.p_id_rubro = p_id_rubro; }
    //public Long getP_id_tipo_seguro() { return p_id_tipo_seguro; }
    //public void setP_id_tipo_seguro(Long p_id_tipo_seguro) { this.p_id_tipo_seguro = p_id_tipo_seguro; }
    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }
    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
