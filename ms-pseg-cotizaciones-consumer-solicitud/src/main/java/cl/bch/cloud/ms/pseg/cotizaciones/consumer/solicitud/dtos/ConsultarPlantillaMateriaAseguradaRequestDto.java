package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Request DTO para consultarPlantillaMateriaAsegurada.
 * Expone p_* en JSON, usa camelCase internamente.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class ConsultarPlantillaMateriaAseguradaRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("p_id_rubro")
    private Long idRubro;

    @JsonProperty("p_id_tipo_seguro")
    private Long idTipoSeguro;
}
