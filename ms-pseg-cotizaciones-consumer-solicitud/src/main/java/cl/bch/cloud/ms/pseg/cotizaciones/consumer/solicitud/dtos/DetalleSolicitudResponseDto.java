package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.List;

/**
 * Orden sugerido: primero código/mensaje; luego OUT escalares; luego cursores; al final estados del SP.
 */
@JsonPropertyOrder({
        "codigo", "mensaje",

        "p_rut_contratante",
        "p_nombre_razon_social_contratante",
        "p_id_rubro",
        "p_nombre_rubro",
        "p_id_tipo_seguro",
        "p_nombre_tipo_seguro",
        "p_fecha_creacion_solicitud",
        "p_id_estado_solicitud",
        "p_nombre_estado",                 // NUEVO
        "p_sla",
        "p_id_ejecutivo_banco",            // NUEVO
        "p_nombre_ejecutivo_banco",        // NUEVO

        "c_asegurados",
        "c_beneficiarios",
        "c_observaciones",

        "vcEstado",
        "vcEstadoCreacion"
})
public class DetalleSolicitudResponseDto {

    private int codigo;
    private String mensaje;

    @JsonProperty("p_rut_contratante")
    private String p_rut_contratante;

    @JsonProperty("p_nombre_razon_social_contratante")
    private String p_nombre_razon_social_contratante;

    @JsonProperty("p_id_rubro")
    private Long p_id_rubro;

    @JsonProperty("p_nombre_rubro")
    private String p_nombre_rubro;

    @JsonProperty("p_id_tipo_seguro")
    private Long p_id_tipo_seguro;

    @JsonProperty("p_nombre_tipo_seguro")
    private String p_nombre_tipo_seguro;

    @JsonProperty("p_fecha_creacion_solicitud")
    private OffsetDateTime p_fecha_creacion_solicitud;

    @JsonProperty("p_id_estado_solicitud")
    private Long p_id_estado_solicitud;

    @JsonProperty("p_nombre_estado")              // NUEVO
    private String p_nombre_estado;

    @JsonProperty("p_sla")
    private String p_sla; // ahora VARCHAR2 en el SP

    @JsonProperty("p_id_ejecutivo_banco")         // NUEVO (VARCHAR en SP)
    private String p_id_ejecutivo_banco;

    @JsonProperty("p_nombre_ejecutivo_banco")     // NUEVO
    private String p_nombre_ejecutivo_banco;

    @JsonProperty("c_asegurados")
    private List<DetalleSolicitudAseguradoDto> c_asegurados;

    @JsonProperty("c_beneficiarios")
    private List<DetalleSolicitudBeneficiarioDto> c_beneficiarios;

    @JsonProperty("c_observaciones")
    private List<DetalleSolicitudObservacionDto> c_observaciones;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

    // Getters & Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getP_rut_contratante() { return p_rut_contratante; }
    public void setP_rut_contratante(String p_rut_contratante) { this.p_rut_contratante = p_rut_contratante; }

    public String getP_nombre_razon_social_contratante() { return p_nombre_razon_social_contratante; }
    public void setP_nombre_razon_social_contratante(String v) { this.p_nombre_razon_social_contratante = v; }

    public Long getP_id_rubro() { return p_id_rubro; }
    public void setP_id_rubro(Long p_id_rubro) { this.p_id_rubro = p_id_rubro; }

    public String getP_nombre_rubro() { return p_nombre_rubro; }
    public void setP_nombre_rubro(String p_nombre_rubro) { this.p_nombre_rubro = p_nombre_rubro; }

    public Long getP_id_tipo_seguro() { return p_id_tipo_seguro; }
    public void setP_id_tipo_seguro(Long p_id_tipo_seguro) { this.p_id_tipo_seguro = p_id_tipo_seguro; }

    public String getP_nombre_tipo_seguro() { return p_nombre_tipo_seguro; }
    public void setP_nombre_tipo_seguro(String p_nombre_tipo_seguro) { this.p_nombre_tipo_seguro = p_nombre_tipo_seguro; }

    public OffsetDateTime getP_fecha_creacion_solicitud() { return p_fecha_creacion_solicitud; }
    public void setP_fecha_creacion_solicitud(OffsetDateTime v) { this.p_fecha_creacion_solicitud = v; }

    public Long getP_id_estado_solicitud() { return p_id_estado_solicitud; }
    public void setP_id_estado_solicitud(Long v) { this.p_id_estado_solicitud = v; }

    public String getP_nombre_estado() { return p_nombre_estado; }                 // NUEVO
    public void setP_nombre_estado(String p_nombre_estado) { this.p_nombre_estado = p_nombre_estado; }

    public String getP_sla() { return p_sla; }
    public void setP_sla(String p_sla) { this.p_sla = p_sla; }

    public String getP_id_ejecutivo_banco() { return p_id_ejecutivo_banco; }      // NUEVO
    public void setP_id_ejecutivo_banco(String v) { this.p_id_ejecutivo_banco = v; }

    public String getP_nombre_ejecutivo_banco() { return p_nombre_ejecutivo_banco; } // NUEVO
    public void setP_nombre_ejecutivo_banco(String v) { this.p_nombre_ejecutivo_banco = v; }

    public List<DetalleSolicitudAseguradoDto> getC_asegurados() { return c_asegurados; }
    public void setC_asegurados(List<DetalleSolicitudAseguradoDto> c_asegurados) { this.c_asegurados = c_asegurados; }

    public List<DetalleSolicitudBeneficiarioDto> getC_beneficiarios() { return c_beneficiarios; }
    public void setC_beneficiarios(List<DetalleSolicitudBeneficiarioDto> c_beneficiarios) { this.c_beneficiarios = c_beneficiarios; }

    public List<DetalleSolicitudObservacionDto> getC_observaciones() { return c_observaciones; }
    public void setC_observaciones(List<DetalleSolicitudObservacionDto> c_observaciones) { this.c_observaciones = c_observaciones; }

    public String getVcEstado() { return vcEstado; }
    public void setVcEstado(String vcEstado) { this.vcEstado = vcEstado; }

    public String getVcEstadoCreacion() { return vcEstadoCreacion; }
    public void setVcEstadoCreacion(String vcEstadoCreacion) { this.vcEstadoCreacion = vcEstadoCreacion; }
}
