package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

/**
 * Respuesta de pcseSPListarGestionSolicitudes.
 * - Solo expone ps_cursor a nivel raíz (norma banco).
 * - Sin pb_cursor/po_cursor en la raíz (van dentro de cada item).
 * - No serializa campos nulos.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "codigo",
    "mensaje",
    "ps_cursor",
    "vcEstado",
    "vcEstadoCreacion"
})
public class ListarGestionSolicitudesResponseDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private Integer codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    /** Lista principal del SP (antes ps_cursor en la raíz). */
    @JsonProperty("ps_cursor")
    private List<ListarGestionSolicitudesItemDto> psCursor;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
