package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarSolicitudesService {
    ListarSolicitudesResponseDto listar(ListarSolicitudesRequestDto req) throws PlataformaBaseException, IllegalArgumentException;
}
