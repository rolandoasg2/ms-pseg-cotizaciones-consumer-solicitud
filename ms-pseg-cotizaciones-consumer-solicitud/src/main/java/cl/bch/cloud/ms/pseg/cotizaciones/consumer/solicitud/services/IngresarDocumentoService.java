package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface IngresarDocumentoService {
    IngresarDocumentoResponseDto ingresar(IngresarDocumentoRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;
}
