package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMonedaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP pcseSPListarMonedas.
 */

public interface ListarMonedaRepository {
	
	/**
     * Listar Moneda.
     *
     * @param idRubro identificador del rubro (JSON: p_id_rubro)
     * @return respuesta normalizada
     * @throws PlataformaBaseException error de integración/SP
     */
	
    ListarMonedaResponseDto listar() throws PlataformaBaseException;
}