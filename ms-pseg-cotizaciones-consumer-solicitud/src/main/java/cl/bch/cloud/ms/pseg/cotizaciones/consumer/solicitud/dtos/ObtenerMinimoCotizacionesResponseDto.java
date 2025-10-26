package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Respuesta estándar:
 *  - codigo/mensaje normalizados según vcEstado/vcEstadoCreacion
 *  - p_minimo_cotizaciones con el valor retornado por el SP
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

@JsonPropertyOrder({ "codigo", "mensaje", "p_minimo_cotizaciones", "vcEstado", "vcEstadoCreacion" })
public class ObtenerMinimoCotizacionesResponseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("p_minimo_cotizaciones")
    private Long minimoCotizaciones;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
