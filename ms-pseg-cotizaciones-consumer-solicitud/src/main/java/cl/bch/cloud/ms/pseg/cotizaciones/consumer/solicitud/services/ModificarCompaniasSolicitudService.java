package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ModificarCompaniasSolicitudService {
    ModificarCompaniasSolicitudResponseDto modificar(ModificarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
