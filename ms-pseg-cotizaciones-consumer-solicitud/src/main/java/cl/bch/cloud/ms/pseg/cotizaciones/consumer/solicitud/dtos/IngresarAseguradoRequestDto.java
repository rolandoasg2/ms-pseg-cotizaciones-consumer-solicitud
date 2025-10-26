package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * DTO de entrada 1:1 con pcseSPIngresaAsegurados.
 * JSON expone snake_case (p_*); modelo interno en camelCase.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder({
        "p_id_solicitud",
        "p_rut_asegurado",
        "p_nombre_razon_social_asegurado",
        "p_mail_asegurado",
        "p_telefono_asegurado",
        "p_region_asegurado",
        "p_ciudad_asegurado",
        "p_comuna_asegurado",
        "p_direccion_asegurado",
        "p_numero_dir_asegurado",
        "p_departamento_block_asegurado",
        "p_casa_asegurado",
        "p_usuario_creacion"
})
public class IngresarAseguradoRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long idSolicitud;

    @NotBlank
    @JsonProperty("p_rut_asegurado")
    private String rutAsegurado;

    @JsonProperty("p_nombre_razon_social_asegurado")
    private String nombreRazonSocialAsegurado;

    @JsonProperty("p_mail_asegurado")
    private String mailAsegurado;

    @JsonProperty("p_telefono_asegurado")
    private String telefonoAsegurado;

    @JsonProperty("p_region_asegurado")
    private String regionAsegurado;

    @JsonProperty("p_ciudad_asegurado")
    private String ciudadAsegurado;

    @JsonProperty("p_comuna_asegurado")
    private String comunaAsegurado;

    @JsonProperty("p_direccion_asegurado")
    private String direccionAsegurado;

    @JsonProperty("p_numero_dir_asegurado")
    private String numeroDirAsegurado;

    @JsonProperty("p_departamento_block_asegurado")
    private String departamentoBlockAsegurado;

    @JsonProperty("p_casa_asegurado")
    private String casaAsegurado;

    @NotBlank
    @JsonProperty("p_usuario_creacion")
    private String usuarioCreacion;
}
