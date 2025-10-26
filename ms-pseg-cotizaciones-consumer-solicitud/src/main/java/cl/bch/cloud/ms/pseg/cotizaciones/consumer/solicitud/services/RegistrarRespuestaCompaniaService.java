package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface RegistrarRespuestaCompaniaService {
	RegistrarRespuestaCompaniaResponseDto registrarRespuestaCompania(RegistrarRespuestaCompaniaRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;

}
