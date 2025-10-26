/*
 * =============================================================================
 * DTO           : ListarBancoItemDto
 * Descripción   : Item del cursor del SP pcseSPListarBanco.
 * Campos        : id_banco, nombre_banco, fecha_creacion, usuario_creacion,
 *                 fecha_modificacion, usuario_modificacion
 * =============================================================================
 */
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class ListarBancoItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("id_banco")
    private Long idBanco;

    @JsonProperty("nombre_banco")
    private String nombreBanco;

    // SP retorna TO_CHAR(...): dejamos String
    @JsonProperty("fecha_creacion")
    private String fechaCreacion;

    @JsonProperty("usuario_creacion")
    private String usuarioCreacion;

    @JsonProperty("fecha_modificacion")
    private String fechaModificacion;

    @JsonProperty("usuario_modificacion")
    private String usuarioModificacion;
}
