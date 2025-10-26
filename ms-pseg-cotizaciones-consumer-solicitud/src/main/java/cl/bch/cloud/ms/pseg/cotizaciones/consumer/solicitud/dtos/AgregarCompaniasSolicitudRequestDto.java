package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * DTO de entrada 1:1 con pcseSPAgregarCompaniasSolicitud.
 * Expone snake_case en JSON (p_*) y mantiene snake_case en campos Java para no romper integraciones.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class AgregarCompaniasSolicitudRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotNull
    @JsonProperty("p_id_compania_seguro")
    private Long p_id_compania_seguro;

    @JsonProperty("p_detalle_solicitud_cotizacion")
    private String p_detalle_solicitud_cotizacion;

    @NotBlank
    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    @NotBlank
    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario;
}
