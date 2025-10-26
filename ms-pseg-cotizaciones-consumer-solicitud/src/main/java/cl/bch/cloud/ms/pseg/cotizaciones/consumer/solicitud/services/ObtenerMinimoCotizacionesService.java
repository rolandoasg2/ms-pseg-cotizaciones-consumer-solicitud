package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio para obtener el mínimo de cotizaciones necesarias.
 * Valida parámetros de entrada y delega en el repositorio.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */
public interface ObtenerMinimoCotizacionesService {

    /**
     * Obtiene el número mínimo de cotizaciones exigidas para una solicitud.
     *
     * @param req request con p_id_solicitud (NUMBER en el SP).
     * @return respuesta normalizada según vcEstado/vcEstadoCreacion.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    ObtenerMinimoCotizacionesResponseDto obtenerMinimo(ObtenerMinimoCotizacionesRequestDto req)
            throws PlataformaBaseException;
}
