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
 * Respuesta para pcseSPIngresoSolicitud.
 * Orden JSON fijo:
 *  1) codigo
 *  2) mensaje
 *  3) p_id_solicitud
 *  4) vcEstado
 *  5) vcEstadoCreacion
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder({ "codigo", "mensaje", "p_id_solicitud", "vcEstado", "vcEstadoCreacion" })
public class IngresoSolicitudResponseDto {
	
	@Serial
	private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    // OUT del SP (nombres y tipos idénticos)
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;

}
