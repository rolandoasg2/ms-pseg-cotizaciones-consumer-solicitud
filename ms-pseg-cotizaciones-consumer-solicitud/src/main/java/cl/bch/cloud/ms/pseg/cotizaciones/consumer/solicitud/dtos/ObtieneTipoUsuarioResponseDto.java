package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/** Respuesta para pcseSPObtieneTipoUsuario. */
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter @ToString @Builder
@JsonPropertyOrder({ "codigo", "mensaje", "p_tipo_usuario", "vcEstado", "vcEstadoCreacion" })
public class ObtieneTipoUsuarioResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private int codigo;

    @JsonProperty("mensaje")
    private String mensaje;

    @JsonProperty("p_tipo_usuario")
    private String tipoUsuario;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
