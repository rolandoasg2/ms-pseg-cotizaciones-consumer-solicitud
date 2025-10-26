package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarCompaniasContactadasService {
    ListarCompaniasContactadasResponseDto listar(ListarCompaniasContactadasRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}