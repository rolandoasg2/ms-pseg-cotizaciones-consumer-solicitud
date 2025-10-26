package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import java.io.Serial;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;



/** Request para pcseSPListarPadreHijo: respeta EXACTAMENTE el nombre del parámetro IN. */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

@JsonInclude(JsonInclude.Include.ALWAYS)
public class ListarPadreHijoRequestDto {

	@Serial
	private static final long serialVersionUID = 1L;

    @NotBlank
    @Size(max = 20) // según tabla: VARCHAR2(20)
    @JsonProperty("id_listapadre")
    private String id_listapadre;


}
