package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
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
public class ListarGestionCotizacionesPenItemDto implements Serializable {
    @Serial private static final long serialVersionUID = 1L;

    @JsonProperty("p_sla")              private String sla;
    @JsonProperty("p_id_Solicitud")     private Long idSolicitud;
    @JsonProperty("p_rut_contratante")  private String rutContratante;
    @JsonProperty("p_nombre_contratante") private String nombreContratante;
    @JsonProperty("p_idrubro")          private Long idRubro;
    @JsonProperty("p_nombre_rubro")     private String nombreRubro;
    @JsonProperty("p_id_tipo_seguro")   private Long idTipoSeguro;
    @JsonProperty("p_nombre_tipo_seguro") private String nombreTipoSeguro;
    @JsonProperty("p_fecha_creacion")   private LocalDateTime fechaCreacion;
}
