package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarCompaniasTipoSeguroRepository {
    ListarCompaniasTipoSeguroResponseDto listar(Long p_rubro, Long p_tipo_seguro)
            throws PlataformaBaseException;
}
