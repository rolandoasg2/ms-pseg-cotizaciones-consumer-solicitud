package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.util.List;

/**
 * Orden de salida (JSON):
 *   1) codigo
 *   2) mensaje
 *   3) p_cursor
 *   4) vcEstado
 *   5) vcEstadoCreacion
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

@JsonPropertyOrder({ "codigo", "mensaje", "p_cursor", "vcEstado", "vcEstadoCreacion" })
public class ListarEstadosResponseDto {

	@Serial
    private static final long serialVersionUID = 1L;
	
	@JsonProperty("codigo")
    private int codigo;

	@JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("p_cursor")
    private List<ListarEstadosItemDto> p_cursor;
    
    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

}
