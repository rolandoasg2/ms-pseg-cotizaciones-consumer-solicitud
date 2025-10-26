package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import java.time.OffsetDateTime;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * =============================================================================
 * Repository   : ModificarDocumentosRepository
 * SP           : pcseSPModificarDocumentos
 * =============================================================================
 */
public interface ModificarDocumentosRepository {

    ModificarDocumentosResponseDto modificar(
            Long p_id_solicitud,
            Long p_corr_documento,
            String p_id_documento_adjunto,
            String p_documento_principal,
            String p_ruta_documento_origen,
            String p_ruta_documento_destino,
            OffsetDateTime p_fecha_modificacion,
            String p_usuario_modificacion
    ) throws PlataformaBaseException;
}
