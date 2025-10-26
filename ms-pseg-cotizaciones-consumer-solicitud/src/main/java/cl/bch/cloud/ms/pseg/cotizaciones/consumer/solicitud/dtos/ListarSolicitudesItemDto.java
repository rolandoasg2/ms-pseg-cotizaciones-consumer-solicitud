package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Item devuelto en p_cursor (coincide con SELECT del SP).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListarSolicitudesItemDto {

    @JsonProperty("id_solicitud") private Long id_solicitud;
    @JsonProperty("fecha_creacion") private String fecha_creacion;
    @JsonProperty("rut_contratante") private String rut_contratante;
    @JsonProperty("nombre_razon_social_contratante") private String nombre_razon_social_contratante;
    @JsonProperty("id_rubro") private Long id_rubro;
    @JsonProperty("nombre_rubro") private String nombre_rubro;
    @JsonProperty("id_tipo_seguro") private Long id_tipo_seguro;
    @JsonProperty("nombre_tipo_seguro") private String nombre_tipo_seguro;
    @JsonProperty("nombre_ejecutivo_banco") private String nombre_ejecutivo_banco;
    @JsonProperty("nombre_coordinador") private String nombre_coordinador;
    @JsonProperty("id_estado_solicitud") private Integer id_estado_solicitud;
    @JsonProperty("descripcion_estado") private String descripcion_estado;

    public Long getId_solicitud() { return id_solicitud; }
    public void setId_solicitud(Long id_solicitud) { this.id_solicitud = id_solicitud; }

    public String getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(String fecha_creacion) { this.fecha_creacion = fecha_creacion; }

    public String getRut_contratante() { return rut_contratante; }
    public void setRut_contratante(String rut_contratante) { this.rut_contratante = rut_contratante; }

    public String getNombre_razon_social_contratante() { return nombre_razon_social_contratante; }
    public void setNombre_razon_social_contratante(String nombre_razon_social_contratante) { this.nombre_razon_social_contratante = nombre_razon_social_contratante; }

    public Long getId_rubro() { return id_rubro; }
    public void setId_rubro(Long id_rubro) { this.id_rubro = id_rubro; }

    public String getNombre_rubro() { return nombre_rubro; }
    public void setNombre_rubro(String nombre_rubro) { this.nombre_rubro = nombre_rubro; }

    public Long getId_tipo_seguro() { return id_tipo_seguro; }
    public void setId_tipo_seguro(Long id_tipo_seguro) { this.id_tipo_seguro = id_tipo_seguro; }

    public String getNombre_tipo_seguro() { return nombre_tipo_seguro; }
    public void setNombre_tipo_seguro(String nombre_tipo_seguro) { this.nombre_tipo_seguro = nombre_tipo_seguro; }

    public String getNombre_ejecutivo_banco() { return nombre_ejecutivo_banco; }
    public void setNombre_ejecutivo_banco(String nombre_ejecutivo_banco) { this.nombre_ejecutivo_banco = nombre_ejecutivo_banco; }

    public String getNombre_coordinador() { return nombre_coordinador; }
    public void setNombre_coordinador(String nombre_coordinador) { this.nombre_coordinador = nombre_coordinador; }

    public Integer getId_estado_solicitud() { return id_estado_solicitud; }
    public void setId_estado_solicitud(Integer id_estado_solicitud) { this.id_estado_solicitud = id_estado_solicitud; }

    public String getDescripcion_estado() { return descripcion_estado; }
    public void setDescripcion_estado(String descripcion_estado) { this.descripcion_estado = descripcion_estado; }
}
