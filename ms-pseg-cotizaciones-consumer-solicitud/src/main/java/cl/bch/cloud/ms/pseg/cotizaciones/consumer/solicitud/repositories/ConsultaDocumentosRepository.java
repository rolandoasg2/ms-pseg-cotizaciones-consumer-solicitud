package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * =============================================================================
 * Repository   : ConsultaDocumentosRepository
 * SP           : pcseSPConsultaDocumentos
 * Notas        :
 *   - Debe invocar el SP con p_id_solicitud (IN),
 *     y mapear p_cursor (OUT), vcEstado (OUT), vcEstadoCreacion (OUT).
 *   - La implementación debe usar getResultList() para mapear el REF_CURSOR
 *     por índice (mismo estándar que ListaProductosRepositoryImpl).
 * =============================================================================
 */
public interface ConsultaDocumentosRepository {

    ConsultaDocumentosResponseDto consultar(Long p_id_solicitud) throws PlataformaBaseException;
}
