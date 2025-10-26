package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import java.io.Serial;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Orden de salida item:
 *   1) id_estado_solicitud
 *   2) nombre_estado
 *   3) color_estado
 *   4) background_estado
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

@JsonPropertyOrder({ "id_estado_solicitud", "nombre_estado", "color_estado", "background_estado" })
public class ListarEstadosItemDto {
 
	@Serial
    private static final long serialVersionUID = 1L;
	
	@JsonProperty("id_estado_solicitud")
    private Long id_estado_solicitud;
	
	@JsonProperty("nombre_estado")
    private String nombre_estado;
	
	@JsonProperty("color_estado")
    private String color_estado;
	
	@JsonProperty("background_estado")
    private String background_estado;

}
