package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface IngresoSolicitudService {
	
	/**
     * Registra una nueva solicitud en el sistema según los datos recibidos.
     * Valida los parámetros de entrada y delega la ejecución al repositorio
     * que invoca el procedimiento almacenado correspondiente.
     *
     * @param req request con los datos necesarios para registrar la solicitud.
     * @return respuesta normalizada desde el repositorio.
     * @throws PlataformaBaseException ante errores de integración o ejecución del SP.
     * @throws IllegalArgumentException si los parámetros de entrada son inválidos.
     */
	
    IngresoSolicitudResponseDto ingresar(final IngresoSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
