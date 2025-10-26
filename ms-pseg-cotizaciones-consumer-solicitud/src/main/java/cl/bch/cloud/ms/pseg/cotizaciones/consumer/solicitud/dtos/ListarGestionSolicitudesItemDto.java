package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * Item de ps_cursor (solicitudes).
 * Requisitos de orden: primero "po_cursor", luego "pb_cursor".
 */
@JsonPropertyOrder({
        "id_solicitud",
        "po_cursor",
        "pb_cursor",
        "rut_contratante",
        "nombre_contratante",
        "rubro",
        "nombre_rubro",
        "id_tipo_seguro",
        "descripcion_tipo_seguro",
        "fecha_creacion",
        "fecha_envio_coordinador",
        "fecha_aprobacion_solicitud",
        "id_estado_solicitud",
        "nombre_estado_solicitud",
        "sla"
})
public class ListarGestionSolicitudesItemDto {

    @JsonProperty("id_solicitud")
    private Long id_solicitud;

    // ANIDADO: Observaciones por solicitud
    @JsonProperty("po_cursor")
    private List<ListarGestionSolicitudesObsItemDto> po_cursor;

    // ANIDADO: Compañías por solicitud (NUEVO)
    @JsonProperty("pb_cursor")
    private List<ListarGestionSolicitudesCompItemDto> pb_cursor;

    @JsonProperty("rut_contratante")
    private String rut_contratante;

    @JsonProperty("nombre_contratante")
    private String nombre_contratante;

    @JsonProperty("rubro")
    private Long rubro;

    @JsonProperty("nombre_rubro")
    private String nombre_rubro;

    @JsonProperty("id_tipo_seguro")
    private Long id_tipo_seguro;

    @JsonProperty("descripcion_tipo_seguro")
    private String descripcion_tipo_seguro;

    @JsonProperty("fecha_creacion")
    private OffsetDateTime fecha_creacion;

    @JsonProperty("fecha_envio_coordinador")
    private OffsetDateTime fecha_envio_coordinador;

    @JsonProperty("fecha_aprobacion_solicitud")
    private OffsetDateTime fecha_aprobacion_solicitud;

    @JsonProperty("id_estado_solicitud")
    private Long id_estado_solicitud;

    @JsonProperty("nombre_estado_solicitud")
    private String nombre_estado_solicitud;

    @JsonProperty("sla")
    private String sla;

    // ===== Getters/Setters =====
    public Long getId_solicitud() { return id_solicitud; }
    public void setId_solicitud(Long id_solicitud) { this.id_solicitud = id_solicitud; }

    public List<ListarGestionSolicitudesObsItemDto> getPo_cursor() { return po_cursor; }
    public void setPo_cursor(List<ListarGestionSolicitudesObsItemDto> po_cursor) { this.po_cursor = po_cursor; }

    public List<ListarGestionSolicitudesCompItemDto> getPb_cursor() { return pb_cursor; }
    public void setPb_cursor(List<ListarGestionSolicitudesCompItemDto> pb_cursor) { this.pb_cursor = pb_cursor; }

    public String getRut_contratante() { return rut_contratante; }
    public void setRut_contratante(String rut_contratante) { this.rut_contratante = rut_contratante; }

    public String getNombre_contratante() { return nombre_contratante; }
    public void setNombre_contratante(String nombre_contratante) { this.nombre_contratante = nombre_contratante; }

    public Long getRubro() { return rubro; }
    public void setRubro(Long rubro) { this.rubro = rubro; }

    public String getNombre_rubro() { return nombre_rubro; }
    public void setNombre_rubro(String nombre_rubro) { this.nombre_rubro = nombre_rubro; }

    public Long getId_tipo_seguro() { return id_tipo_seguro; }
    public void setId_tipo_seguro(Long id_tipo_seguro) { this.id_tipo_seguro = id_tipo_seguro; }

    public String getDescripcion_tipo_seguro() { return descripcion_tipo_seguro; }
    public void setDescripcion_tipo_seguro(String descripcion_tipo_seguro) { this.descripcion_tipo_seguro = descripcion_tipo_seguro; }

    public OffsetDateTime getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(OffsetDateTime fecha_creacion) { this.fecha_creacion = fecha_creacion; }

    public OffsetDateTime getFecha_envio_coordinador() { return fecha_envio_coordinador; }
    public void setFecha_envio_coordinador(OffsetDateTime fecha_envio_coordinador) { this.fecha_envio_coordinador = fecha_envio_coordinador; }

    public OffsetDateTime getFecha_aprobacion_solicitud() { return fecha_aprobacion_solicitud; }
    public void setFecha_aprobacion_solicitud(OffsetDateTime fecha_aprobacion_solicitud) { this.fecha_aprobacion_solicitud = fecha_aprobacion_solicitud; }

    public Long getId_estado_solicitud() { return id_estado_solicitud; }
    public void setId_estado_solicitud(Long id_estado_solicitud) { this.id_estado_solicitud = id_estado_solicitud; }

    public String getNombre_estado_solicitud() { return nombre_estado_solicitud; }
    public void setNombre_estado_solicitud(String nombre_estado_solicitud) { this.nombre_estado_solicitud = nombre_estado_solicitud; }

    public String getSla() { return sla; }
    public void setSla(String sla) { this.sla = sla; }
}
