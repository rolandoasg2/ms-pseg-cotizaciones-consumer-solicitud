package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio para cargar/actualizar la propuesta firmada vinculada a una solicitud.
 */
public interface CargarPropuestaFirmadaService {

    /**
     * Invoca el SP pcseSPCargarPropuestaFirmada con los parámetros del request.
     * @param req parámetros de entrada
     * @return respuesta con OUTs del SP y el código/mensaje de negocio
     * @throws PlataformaBaseException error controlado de negocio
     * @throws IllegalArgumentException validaciones de entrada inválidas
     */
    CargarPropuestaFirmadaResponseDto cargar(final CargarPropuestaFirmadaRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
