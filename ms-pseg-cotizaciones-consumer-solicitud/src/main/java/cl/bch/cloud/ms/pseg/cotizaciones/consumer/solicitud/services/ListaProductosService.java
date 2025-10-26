package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio de consulta de productos (tipos de seguros) por rubro.
 * Valida parámetros de entrada y delega en el repositorio.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */
public interface ListaProductosService {

    /**
     * Lista productos por rubro.
     *
     * @param req request con el idRubro (JSON: p_id_rubro).
     * @return respuesta normalizada desde el repositorio.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    ListaProductosResponseDto listar(ListaProductosRequestDto req) throws PlataformaBaseException;
}
