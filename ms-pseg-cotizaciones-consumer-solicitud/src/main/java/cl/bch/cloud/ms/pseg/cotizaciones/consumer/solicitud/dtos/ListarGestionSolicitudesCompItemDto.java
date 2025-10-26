package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.OffsetDateTime;

@JsonPropertyOrder({
        "id_solicitud",
        "id_compania_seguro",
        "nombre_compania_seguro",
        "id_estado_cotizacion",
        "nombre_estado_cotizacion",
        "fecha_creacion_cotizacion",
        "fecha_envio_cotizacion",
        "fecha_recepcion_cotizacion",
        "fecha_aprob_recha_cotizacion",
        "dias_transcurridos"
})
public class ListarGestionSolicitudesCompItemDto {

    @JsonProperty("id_solicitud")
    private Long id_solicitud; // NUEVO: viene en pb_cursor[0]

    @JsonProperty("id_compania_seguro")
    private Long id_compania_seguro;

    @JsonProperty("nombre_compania_seguro")
    private String nombre_compania_seguro;

    @JsonProperty("id_estado_cotizacion")
    private Long id_estado_cotizacion;

    @JsonProperty("nombre_estado_cotizacion")
    private String nombre_estado_cotizacion;

    @JsonProperty("fecha_creacion_cotizacion")
    private OffsetDateTime fecha_creacion_cotizacion;

    @JsonProperty("fecha_envio_cotizacion")
    private OffsetDateTime fecha_envio_cotizacion;

    @JsonProperty("fecha_recepcion_cotizacion")
    private OffsetDateTime fecha_recepcion_cotizacion;

    @JsonProperty("fecha_aprob_recha_cotizacion")
    private OffsetDateTime fecha_aprob_recha_cotizacion;

    @JsonProperty("dias_transcurridos")
    private Long dias_transcurridos;

    // ===== Getters/Setters =====
    public Long getId_solicitud() { return id_solicitud; }
    public void setId_solicitud(Long id_solicitud) { this.id_solicitud = id_solicitud; }

    public Long getId_compania_seguro() { return id_compania_seguro; }
    public void setId_compania_seguro(Long id_compania_seguro) { this.id_compania_seguro = id_compania_seguro; }

    public String getNombre_compania_seguro() { return nombre_compania_seguro; }
    public void setNombre_compania_seguro(String nombre_compania_seguro) { this.nombre_compania_seguro = nombre_compania_seguro; }

    public Long getId_estado_cotizacion() { return id_estado_cotizacion; }
    public void setId_estado_cotizacion(Long id_estado_cotizacion) { this.id_estado_cotizacion = id_estado_cotizacion; }

    public String getNombre_estado_cotizacion() { return nombre_estado_cotizacion; }
    public void setNombre_estado_cotizacion(String nombre_estado_cotizacion) { this.nombre_estado_cotizacion = nombre_estado_cotizacion; }

    public OffsetDateTime getFecha_creacion_cotizacion() { return fecha_creacion_cotizacion; }
    public void setFecha_creacion_cotizacion(OffsetDateTime fecha_creacion_cotizacion) { this.fecha_creacion_cotizacion = fecha_creacion_cotizacion; }

    public OffsetDateTime getFecha_envio_cotizacion() { return fecha_envio_cotizacion; }
    public void setFecha_envio_cotizacion(OffsetDateTime fecha_envio_cotizacion) { this.fecha_envio_cotizacion = fecha_envio_cotizacion; }

    public OffsetDateTime getFecha_recepcion_cotizacion() { return fecha_recepcion_cotizacion; }
    public void setFecha_recepcion_cotizacion(OffsetDateTime fecha_recepcion_cotizacion) { this.fecha_recepcion_cotizacion = fecha_recepcion_cotizacion; }

    public OffsetDateTime getFecha_aprob_recha_cotizacion() { return fecha_aprob_recha_cotizacion; }
    public void setFecha_aprob_recha_cotizacion(OffsetDateTime fecha_aprob_recha_cotizacion) { this.fecha_aprob_recha_cotizacion = fecha_aprob_recha_cotizacion; }

    public Long getDias_transcurridos() { return dias_transcurridos; }
    public void setDias_transcurridos(Long dias_transcurridos) { this.dias_transcurridos = dias_transcurridos; }
}
