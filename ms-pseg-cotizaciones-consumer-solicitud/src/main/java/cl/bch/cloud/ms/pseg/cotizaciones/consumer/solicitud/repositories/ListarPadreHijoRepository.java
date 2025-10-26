package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP pcseSPListaPadreHijo.
 */
public interface ListarPadreHijoRepository {
	
	/**
     * Lista productos padre e hijo.
     *
     * @param idRubro identificador del rubro (JSON: p_id_listapadre)
     * @return respuesta normalizada
     * @throws PlataformaBaseException error de integración/SP
     */
	
    ListarPadreHijoResponseDto listar(String id_listapadre) throws PlataformaBaseException;
}
