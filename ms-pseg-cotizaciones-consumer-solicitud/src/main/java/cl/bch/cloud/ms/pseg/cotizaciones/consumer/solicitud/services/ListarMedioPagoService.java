package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMedioPagoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarMedioPagoService {
    ListarMedioPagoResponseDto listar() throws PlataformaBaseException, IllegalArgumentException;
}
