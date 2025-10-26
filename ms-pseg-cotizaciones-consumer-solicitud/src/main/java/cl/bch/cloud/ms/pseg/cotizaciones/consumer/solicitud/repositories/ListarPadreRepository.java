package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/** Repository para invocar pcseSPListarPadre. 
  * Devuelve DTO ya normalizado (cósigo/mensaje) 
  * */

public interface ListarPadreRepository {
	
	/**
     * Lista los estados disponibles del sistema.
     *
     * Invoca el procedimiento almacenado pcseSPListarPadre, 
     * el cual devuelve un cursor con los estados y los valores de salida:
     * @return respuesta normalizada en un objeto  ListarEstadosResponseDto
     * @throws PlataformaBaseException si ocurre un error de integración o de ejecución del SP
     */
	
    ListarPadreResponseDto listar() throws PlataformaBaseException;
}
