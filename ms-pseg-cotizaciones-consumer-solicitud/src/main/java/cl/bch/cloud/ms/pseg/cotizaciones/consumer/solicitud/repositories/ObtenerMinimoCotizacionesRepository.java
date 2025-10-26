package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para consulta del mínimo de cotizaciones.
 */
public interface ObtenerMinimoCotizacionesRepository {

    /**
     * Ejecuta la consulta del mínimo de cotizaciones para la solicitud dada.
     *
     * @param p_id_solicitud NUMBER (según SP).
     * @return respuesta normalizada con p_minimo_cotizaciones.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    ObtenerMinimoCotizacionesResponseDto obtenerMinimo(Long p_id_solicitud)
            throws PlataformaBaseException;
}
