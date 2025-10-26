package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.util.ArrayList;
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
public class ListarPadreHijoResponseDto {

	@Serial
    private static final long serialVersionUID = 1L;
	
    private int codigo;
    private String mensaje;

    @JsonProperty("p_cursor")
    private List<ListarPadreHijoItemDto> p_cursor = new ArrayList<>(); // nunca null

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

}
