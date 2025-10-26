package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface DetalleSolicitudRepository {
    DetalleSolicitudResponseDto detallar(Long p_id_solicitud) throws PlataformaBaseException;
}
