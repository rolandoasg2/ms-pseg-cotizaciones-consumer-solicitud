package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio para aprobar una cotización.
 * Valida parámetros de entrada y delega en el repositorio.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */
public interface AprobarCotizacionService {

    /**
     * Aprueba una cotización.
     *
     * @param req request con los parámetros p_* (JSON).
     * @return respuesta normalizada según vcEstado/vcEstadoCreacion.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    AprobarCotizacionResponseDto aprobar(AprobarCotizacionRequestDto req) throws PlataformaBaseException;
}
