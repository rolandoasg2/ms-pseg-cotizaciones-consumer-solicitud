package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para aprobación de cotización.
 * (Se mantiene la firma con DTO para no romper dependencias existentes).
 */
public interface AprobarCotizacionRepository {

    /**
     * Ejecuta la aprobación de una cotización.
     *
     * @param req DTO con parámetros 1:1 del SP.
     * @return respuesta normalizada con código/mensaje.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    AprobarCotizacionResponseDto aprobar(AprobarCotizacionRequestDto req) throws PlataformaBaseException;
}
