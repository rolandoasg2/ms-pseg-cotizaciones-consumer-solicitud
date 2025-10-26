package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.time.OffsetDateTime;

/**
 * Orden del item según SELECT del SP:
 *   0) id_listahijo
 *   1) descripcion_listahijo
 *   2) fecha_creacion
 *   3) usuario_creacion
 *   4) fecha_modificacion
 *   5) usuario_modificacion
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

@JsonPropertyOrder({
        "id_listahijo",
        "descripcion_listahijo",
        "fecha_creacion",
        "usuario_creacion",
        "fecha_modificacion",
        "usuario_modificacion"
})
public class ListarPadreHijoItemDto {

	 @Serial
	 private static final long serialVersionUID = 1L;

	 @JsonProperty("id_listahijo")
	    private String idListahijo;

	    @JsonProperty("descripcion_listahijo")
	    private String descripcionListahijo;

	    @JsonProperty("fecha_creacion")
	    private OffsetDateTime fechaCreacion;

	    @JsonProperty("usuario_creacion")
	    private String usuarioCreacion;

	    @JsonProperty("fecha_modificacion")
	    private OffsetDateTime fechaModificacion;

	    @JsonProperty("usuario_modificacion")
	    private String usuarioModificacion;
	

}



