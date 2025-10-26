package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMonedaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio de consulta de listar Moneda
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */

public interface ListarMonedaService {
	
	/**
     * Lista los datos de listarmoneda registrados en el sistema.
     *
     * Invoca el repositorio que llama al procedimiento almacenado
     * PCSESPLISTARMONEDA, el cual retorna un cursor con los estados,
     * además de los valores de salida.
     *
     * @return respuesta normalizada desde el repositorio.
     * @throws PlataformaBaseException ante errores de integración o ejecución del SP.
     */ 
	
    ListarMonedaResponseDto listar() throws PlataformaBaseException;
}