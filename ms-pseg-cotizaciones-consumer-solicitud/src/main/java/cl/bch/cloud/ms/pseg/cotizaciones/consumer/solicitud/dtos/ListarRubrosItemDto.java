package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * Item devuelto por el cursor p_cursor de pcseSPListaRubros.
 * Expone snake_case en JSON y usa camelCase internamente en Java.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class ListarRubrosItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("id_rubro")
    private Long idRubro;

    @JsonProperty("nombre_rubro")
    private String nombreRubro;

    @JsonProperty("estado_rubro")
    private String estadoRubro;

    // Si el SP devuelve TO_CHAR(…): String; si cambian a DATE/TIMESTAMP, ajustamos el tipo.
    @JsonProperty("fecha_creacion")
    private String fechaCreacion;

    @JsonProperty("usuario_creacion")
    private String usuarioCreacion;

    @JsonProperty("fecha_modificacion")
    private String fechaModificacion;

    @JsonProperty("usuario_modificacion")
    private String usuarioModificacion;
}
