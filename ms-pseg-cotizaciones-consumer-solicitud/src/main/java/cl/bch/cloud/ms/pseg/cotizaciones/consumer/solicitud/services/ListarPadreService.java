package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;


/**
 * Servicio de consulta de listar padre
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */

public interface ListarPadreService {
	
	  /**
     * Lista los datos de listarpadre registrados en el sistema.
     *
     * Invoca el repositorio que llama al procedimiento almacenado
     * PCSESPLISTARPADRE, el cual retorna un cursor con los estados,
     * además de los valores de salida.
     *
     * @return respuesta normalizada desde el repositorio.
     * @throws PlataformaBaseException ante errores de integración o ejecución del SP.
     */ 
	
    ListarPadreResponseDto listar() throws PlataformaBaseException;
}
