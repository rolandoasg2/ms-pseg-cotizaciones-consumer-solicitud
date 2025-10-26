package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminaAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface EliminaAseguradoRepository {
    EliminaAseguradoResponseDto eliminar(Long idSolicitud, String rutAsegurado)
            throws PlataformaBaseException;
}
