package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Respuesta para AprobarCotizacion.
 * Orden JSON fijo: codigo, mensaje, vcEstado, vcEstadoCreacion.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

@JsonPropertyOrder({ "codigo", "mensaje", "vcEstado", "vcEstadoCreacion" })
public class AprobarCotizacionResponseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
