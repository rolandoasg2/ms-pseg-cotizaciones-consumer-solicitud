package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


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
 *   0) id_listapadre
 *   1) descripcion_listapadre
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

@JsonPropertyOrder({"id_listapadre", "descripcion_listapadre", "fecha_creacion", "usuario_creacion", "fecha_modificacion", "usuario_modificacion" })
public class ListarPadreItemDto {
	
	@Serial
    private static final long serialVersionUID = 1L;

    private String id_listapadre;             
    private String descripcion_listapadre;
    private OffsetDateTime fecha_creacion;
    private String usuario_creacion;
    private OffsetDateTime fecha_modificacion; 
    private String usuario_modificacion;       

}
