package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Respuesta de /cotizaciones/enviarSolicitudCompanias
 * - Se oculta temporalmente el cursor p_cursor con @JsonIgnore.
 * - Se fuerza el orden de propiedades en el JSON con @JsonPropertyOrder.
 *   (Para volver a exponer p_cursor, elimina @JsonIgnore).
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
@JsonInclude(JsonInclude.Include.ALWAYS)
@JsonPropertyOrder({ "codigo", "mensaje", "vcEstado", "vcEstadoCreacion", "p_cursor" })
public class EnviarSolicitudCompaniasResponseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private int codigo;
    private String mensaje;

    // 🔒 TEMP: ocultar el cursor en la respuesta JSON
    @JsonIgnore
    @JsonProperty("p_cursor")
    private List<EnviarSolicitudCompaniasItemDto> cursor;

    private String vcEstado;
    private String vcEstadoCreacion;
}
