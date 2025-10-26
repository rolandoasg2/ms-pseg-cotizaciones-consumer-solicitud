package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP pcseSPIngresoSolicitud.
 */

public interface IngresoSolicitudRepository {
	
	/**
     * Registra una nueva solicitud en el sistema invocando el procedimiento almacenado pcseSPIngresoSolicitud.
     * @param request DTO con los parámetros de entrada requeridos por el SP.
     * @return respuesta normalizada con el resultado de la operación.
     * @throws PlataformaBaseException si ocurre un error en la ejecución o integración del procedimiento almacenado.
     */
	
    IngresoSolicitudResponseDto ingresar(IngresoSolicitudRequestDto request) throws PlataformaBaseException;
}
