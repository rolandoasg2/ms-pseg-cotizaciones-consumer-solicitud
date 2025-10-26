package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP pcseSPListarAsegurados.
 */
public interface ListarAseguradosRepository {

    /**
     * Lista los asegurados asociados a una solicitud.
     *
     * @param idSolicitud identificador de la solicitud (JSON: p_id_solicitud)
     * @return respuesta normalizada
     * @throws PlataformaBaseException error de integración o ejecución del SP
     */
    ListarAseguradosResponseDto listar(Long idSolicitud) throws PlataformaBaseException;
}
