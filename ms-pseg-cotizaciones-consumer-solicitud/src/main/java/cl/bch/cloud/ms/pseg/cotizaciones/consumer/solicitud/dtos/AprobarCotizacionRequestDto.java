package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Request DTO que mapea 1:1 los parámetros del SP.
 * Mantiene los nombres EXACTOS esperados por el SP (snake_case).
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder({ "p_id_solicitud", "p_id_compania_seguro", "p_id_usuario", "p_tipo_usuario" })
public class AprobarCotizacionRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotNull
    @JsonProperty("p_id_compania_seguro")
    private Long p_id_compania_seguro;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    /** E = Ejecutivo, C = Cliente, S = Sistema (ejemplo). */
    @NotBlank
    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario;
}
