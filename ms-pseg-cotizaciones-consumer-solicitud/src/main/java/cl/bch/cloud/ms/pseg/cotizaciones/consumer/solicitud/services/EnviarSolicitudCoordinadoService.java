package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface EnviarSolicitudCoordinadoService {
    EnviarSolicitudCoordinadoResponseDto enviar(EnviarSolicitudCoordinadoRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;
}
