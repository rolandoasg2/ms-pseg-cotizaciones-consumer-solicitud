package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Respuesta para ListaProductos.
 * Mantiene el orden y nombres JSON exigidos por el contrato del SP.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

@JsonPropertyOrder({ "codigo", "mensaje", "c_TipoSeguros", "vcEstado", "vcEstadoCreacion" })
public class ListaProductosResponseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @JsonProperty("codigo")
    private int codigo;


    @JsonProperty("mensaje")
    private String mensaje;


    @JsonProperty("c_TipoSeguros")
    private List<ListaProductosItemDto> tipoSeguros;


    @JsonProperty("vcEstado")
    private String vcEstado;


    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
