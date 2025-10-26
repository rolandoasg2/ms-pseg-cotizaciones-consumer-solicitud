package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface EliminarDocumentosService {
    EliminarDocumentosResponseDto eliminar(EliminarDocumentosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
