package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface DevolverSolicitudService {
    DevolverSolicitudResponseDto devolver(DevolverSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
