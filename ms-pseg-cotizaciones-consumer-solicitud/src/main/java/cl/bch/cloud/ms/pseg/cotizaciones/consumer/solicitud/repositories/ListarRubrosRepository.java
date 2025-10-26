package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarRubrosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repository: acceso al SP pcseSPListaRubros.
 */
public interface ListarRubrosRepository {

    /**
     * Invoca el SP y retorna la respuesta normalizada.
     * @return respuesta con cursor y estado del SP
     * @throws PlataformaBaseException error técnico al invocar el SP
     */
    ListarRubrosResponseDto listar() throws PlataformaBaseException;
}
