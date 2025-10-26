package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import lombok.*;

import java.io.Serial;


/**
 * Item devuelto por el cursor c_TipoSeguros.
 * Expone snake_case en JSON y usa camelCase internamente en Java.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder

/**
 * Item devuelto por el cursor del SP pcseSPListarAsegurados.
 * Setters/getters en camelCase, propiedades mapeadas 1:1 con columnas del cursor.
 * Fechas se entregan formateadas a texto por el Repository (yyyy-MM-dd HH:mm:ss).
 */

public class ListarAseguradosItemDto {
	
    @Serial
    private static final long serialVersionUID = 1L;
 
    private String rutAsegurado;
    private String nombreRazonSocialAsegurado;
    private String mailAsegurado;
    private String telefonoAsegurado;
    private String regionAsegurado;
    private String ciudadAsegurado;
    private String comunaAsegurado;
    private String direccionAsegurado;
    private String numeroDirAsegurado;
    private String departamentoBlockAsegurado;
    private String casaAsegurado;
    private String fechaCreacion;
    private String usuarioCreacion;
    private String fechaModificacion;
    private String usuarioModificacion;
 
}
