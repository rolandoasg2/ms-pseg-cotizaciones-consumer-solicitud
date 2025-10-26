package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class ObtenerMinimoCotizacionesItemDto implements Serializable {
    @Serial private static final long serialVersionUID = 1L;
    @JsonProperty("p_minimo_cotizaciones")
    private Long minimoCotizaciones;
}
