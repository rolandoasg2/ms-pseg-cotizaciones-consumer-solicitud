package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface AgregarCompaniasSolicitudService {
    AgregarCompaniasSolicitudResponseDto agregar(AgregarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
