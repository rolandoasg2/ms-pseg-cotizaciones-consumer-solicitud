package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface DetalleSolicitudService {
    DetalleSolicitudResponseDto obtenerDetalleSolicitud(DetalleSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
