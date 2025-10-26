package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/** Request DTO para pcseSPObtieneTipoUsuario. */
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter @ToString @Builder
public class ObtieneTipoUsuarioRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @NotBlank
    @JsonProperty("p_id_perfil")
    private String idPerfil;
}
