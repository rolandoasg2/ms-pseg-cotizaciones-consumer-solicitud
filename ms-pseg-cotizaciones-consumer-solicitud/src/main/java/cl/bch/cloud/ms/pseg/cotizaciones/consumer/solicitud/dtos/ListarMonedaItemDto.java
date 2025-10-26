package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import java.io.Serial;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Item del cursor de pcseSPListarMoneda
 * Orden del SELECT:
 *   0) id_moneda (NUMBER)
 *   1) nombre_moneda (VARCHAR2)
 *   2) fecha_creacion (TO_CHAR 'YYYY-MM-DD')
 *   3) usuario_creacion (VARCHAR2)
 *   4) fecha_modificacion (TO_CHAR 'YYYY-MM-DD')
 *   5) usuario_modificacion (VARCHAR2)
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

@JsonPropertyOrder({
        "id_moneda",
        "nombre_moneda",
        "fecha_creacion",
        "usuario_creacion",
        "fecha_modificacion",
        "usuario_modificacion"
})
public class ListarMonedaItemDto {

    @Serial
    private static final long serialVersionUID = 1L;
    
    private Long   id_moneda;
    private String nombre_moneda;
    private String fecha_creacion;
    private String usuario_creacion;
    private String fecha_modificacion;   
    private String usuario_modificacion; 

}
