package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarEstadosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio de consulta de estados disponibles.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */


public interface ListarEstadosService {
	
	   /**
     * Lista los estados registrados en el sistema.
     *
     * Invoca el repositorio que llama al procedimiento almacenado
     * , el cual retorna un cursor con los estados,
     * además de los valores de salida.
     *
     * @return respuesta normalizada desde el repositorio.
     * @throws PlataformaBaseException ante errores de integración o ejecución del SP.
     */ 
	
    ListarEstadosResponseDto listar() throws PlataformaBaseException;
}
