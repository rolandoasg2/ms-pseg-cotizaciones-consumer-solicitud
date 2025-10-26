package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * =============================================================================
 * Service      : ModificarDocumentosService
 * =============================================================================
 */
public interface ModificarDocumentosService {

    ModificarDocumentosResponseDto modificar(ModificarDocumentosRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;
}
