package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio de consulta de listas padre e hijo.
 * Valida los parámetros de entrada y delega la ejecución al repositorio.
 */

public interface ListarPadreHijoService {
	
	 /**
     * Lista los registros padre e hijo según los parámetros recibidos.
     *
     * @param request request con los datos necesarios para la consulta.
     * @return respuesta normalizada desde el repositorio.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
	
    ListarPadreHijoResponseDto listar(ListarPadreHijoRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;
}
