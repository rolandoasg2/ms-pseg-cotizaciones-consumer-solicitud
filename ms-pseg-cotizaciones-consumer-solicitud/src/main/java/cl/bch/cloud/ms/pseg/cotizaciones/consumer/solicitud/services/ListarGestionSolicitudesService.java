package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesResponseDto;

public interface ListarGestionSolicitudesService {
    ListarGestionSolicitudesResponseDto listar(ListarGestionSolicitudesRequestDto request);
}
