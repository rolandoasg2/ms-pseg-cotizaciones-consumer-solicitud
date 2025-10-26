package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarCompaniasTipoSeguroService {
    ListarCompaniasTipoSeguroResponseDto listar(ListarCompaniasTipoSeguroRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
