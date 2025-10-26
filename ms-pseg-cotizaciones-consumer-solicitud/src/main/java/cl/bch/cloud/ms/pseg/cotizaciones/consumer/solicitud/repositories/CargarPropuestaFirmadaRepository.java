package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Puerta de acceso al SP pcseSPCargarPropuestaFirmada.
 */
public interface CargarPropuestaFirmadaRepository {

    /**
     * Ejecuta el SP con los parámetros entregados en el request.
     * @param req parámetros del SP
     * @return respuesta con OUTs y código/mensaje de negocio
     * @throws PlataformaBaseException error controlado en la invocación
     */
    CargarPropuestaFirmadaResponseDto cargar(final CargarPropuestaFirmadaRequestDto req)
            throws PlataformaBaseException;
}
