package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Service: valida entrada y delega al Repository.
 */
public interface ListarGestionCotizacionesService {
    ListarGestionCotizacionesResponseDto listar(ListarGestionCotizacionesRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
