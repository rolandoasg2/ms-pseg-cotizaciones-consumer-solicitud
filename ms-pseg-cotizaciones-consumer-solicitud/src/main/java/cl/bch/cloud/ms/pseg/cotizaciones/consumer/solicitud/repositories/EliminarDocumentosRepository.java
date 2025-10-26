package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import java.time.OffsetDateTime;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface EliminarDocumentosRepository {

    EliminarDocumentosResponseDto eliminar(Long p_id_solicitud,
                                           Long p_corr_documento,
                                           OffsetDateTime p_fecha_modificacion,
                                           String p_usuario_modificacion)
            throws PlataformaBaseException;
}
