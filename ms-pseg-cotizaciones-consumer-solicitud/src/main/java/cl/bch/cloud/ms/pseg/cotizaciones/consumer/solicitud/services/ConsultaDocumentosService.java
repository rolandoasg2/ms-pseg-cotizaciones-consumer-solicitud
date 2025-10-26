package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * =============================================================================
 * Service      : ConsultaDocumentosService
 * Responsabilidad:
 *   - Orquestar validaciones básicas y delegar la consulta al repositorio.
 *   - La implementación debe normalizar código/mensaje acorde al vcEstado del SP.
 * Contrato:
 *   - Mantiene la firma con throws para alinear el estándar del proyecto.
 * =============================================================================
 */
public interface ConsultaDocumentosService {

    ConsultaDocumentosResponseDto consultar(ConsultaDocumentosRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;
}
