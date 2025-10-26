/*
 * =============================================================================
 * DTO           : ListarBancoResponseDto
 * Descripción   : Respuesta estandarizada del endpoint listarBanco.
 * Orden JSON    : codigo, mensaje, p_cursor, vcEstado, vcEstadoCreacion
 * =============================================================================
 */
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder({ "codigo", "mensaje", "p_cursor", "vcEstado", "vcEstadoCreacion" })
public class ListarBancoResponseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    // Exponemos como "p_cursor" (contrato del SP)
    @JsonProperty("p_cursor")
    private List<ListarBancoItemDto> cursor;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
