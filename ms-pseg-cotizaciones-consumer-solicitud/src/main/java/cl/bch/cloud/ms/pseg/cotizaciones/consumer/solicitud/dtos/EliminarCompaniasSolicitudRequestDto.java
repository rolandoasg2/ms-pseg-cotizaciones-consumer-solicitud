package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * DTO de entrada para la operación de eliminación de compañías de una solicitud.
 * Expone snake_case en JSON (p_*) y usa camelCase internamente en Java.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class EliminarCompaniasSolicitudRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long idSolicitud;

    @NotNull
    @JsonProperty("p_id_compania_seguro")
    private Long idCompaniaSeguro;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String idUsuario;

    @NotBlank
    @JsonProperty("p_tipo_usuario")
    private String tipoUsuario;
}
