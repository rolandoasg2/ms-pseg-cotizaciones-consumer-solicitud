package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public class ListarGestionSolicitudesObsItemDto {

    @JsonProperty("id_solicitud")
    private Long id_solicitud;

    @JsonProperty("fecha_creacion_observacion")
    private OffsetDateTime fecha_creacion_observacion;

    @JsonProperty("fecha_correccion_observacion")
    private OffsetDateTime fecha_correccion_observacion;

    @JsonProperty("observacion")
    private String observacion;

    @JsonProperty("id_coordinador")
    private String id_coordinador;

    @JsonProperty("nombre_coordinador")
    private String nombre_coordinador;

    // getters/setters
    public Long getId_solicitud() { return id_solicitud; }
    public void setId_solicitud(Long id_solicitud) { this.id_solicitud = id_solicitud; }

    public OffsetDateTime getFecha_creacion_observacion() { return fecha_creacion_observacion; }
    public void setFecha_creacion_observacion(OffsetDateTime v) { this.fecha_creacion_observacion = v; }

    public OffsetDateTime getFecha_correccion_observacion() { return fecha_correccion_observacion; }
    public void setFecha_correccion_observacion(OffsetDateTime v) { this.fecha_correccion_observacion = v; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public String getId_coordinador() { return id_coordinador; }
    public void setId_coordinador(String id_coordinador) { this.id_coordinador = id_coordinador; }

    public String getNombre_coordinador() { return nombre_coordinador; }
    public void setNombre_coordinador(String nombre_coordinador) { this.nombre_coordinador = nombre_coordinador; }
}
