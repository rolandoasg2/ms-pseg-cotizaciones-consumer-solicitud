package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * DTO de entrada 1:1 con el SP.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder({ "p_id_solicitud", "p_id_usuario", "p_tipo_usuario" })
public class EnviarSolicitudCompaniasRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long idSolicitud;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String idUsuario;


    @NotBlank
    @JsonProperty("p_tipo_usuario")
    private String tipoUsuario;
}
