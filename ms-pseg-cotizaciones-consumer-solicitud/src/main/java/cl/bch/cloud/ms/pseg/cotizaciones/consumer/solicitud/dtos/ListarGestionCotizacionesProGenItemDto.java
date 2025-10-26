package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "p_sla",
        "p_id_Solicitud",
        "p_rut_contratante",
        "p_nombre_contratante",
        "p_idrubro",
        "p_nombre_rubro",
        "p_id_tipo_seguro",
        "p_nombre_tipo_seguro",
        "p_fecha_creacion"
})
public class ListarGestionCotizacionesProGenItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("p_sla")
    private String sla;

    @JsonProperty("p_id_Solicitud")
    private Long idSolicitud;

    @JsonProperty("p_rut_contratante")
    private String rutContratante;

    @JsonProperty("p_nombre_contratante")
    private String nombreContratante;

    @JsonProperty("p_idrubro")
    private Long idRubro;

    @JsonProperty("p_nombre_rubro")
    private String nombreRubro;

    @JsonProperty("p_id_tipo_seguro")
    private Long idTipoSeguro;

    @JsonProperty("p_nombre_tipo_seguro")
    private String nombreTipoSeguro;

    @JsonProperty("p_fecha_creacion")
    private LocalDateTime fechaCreacion;

    public String getSla() { return sla; }
    public void setSla(final String sla) { this.sla = sla; }

    public Long getIdSolicitud() { return idSolicitud; }
    public void setIdSolicitud(final Long idSolicitud) { this.idSolicitud = idSolicitud; }

    public String getRutContratante() { return rutContratante; }
    public void setRutContratante(final String rutContratante) { this.rutContratante = rutContratante; }

    public String getNombreContratante() { return nombreContratante; }
    public void setNombreContratante(final String nombreContratante) { this.nombreContratante = nombreContratante; }

    public Long getIdRubro() { return idRubro; }
    public void setIdRubro(final Long idRubro) { this.idRubro = idRubro; }

    public String getNombreRubro() { return nombreRubro; }
    public void setNombreRubro(final String nombreRubro) { this.nombreRubro = nombreRubro; }

    public Long getIdTipoSeguro() { return idTipoSeguro; }
    public void setIdTipoSeguro(final Long idTipoSeguro) { this.idTipoSeguro = idTipoSeguro; }

    public String getNombreTipoSeguro() { return nombreTipoSeguro; }
    public void setNombreTipoSeguro(final String nombreTipoSeguro) { this.nombreTipoSeguro = nombreTipoSeguro; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(final LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}
