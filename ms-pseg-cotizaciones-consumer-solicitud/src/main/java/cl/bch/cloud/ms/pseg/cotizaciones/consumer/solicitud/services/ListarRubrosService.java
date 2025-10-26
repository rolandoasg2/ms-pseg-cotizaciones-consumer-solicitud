package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarRubrosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Service: orquesta la llamada al repositorio y normaliza errores nulos.
 */
public interface ListarRubrosService {

    /**
     * Lista rubros (sin parámetros).
     * @return respuesta con cursor y estado
     * @throws PlataformaBaseException error técnico
     */
    ListarRubrosResponseDto listar() throws PlataformaBaseException;
}
