package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarEstadosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar pcseSPListarEstados.
 * Devuelve el ResponseDto ya normalizado (codigo/mensaje).
 */

public interface ListarEstadosRepository {

    /**
     * Lista los estados disponibles del sistema.
     *
     * Invoca el procedimiento almacenado PCSESPLISTARESTADOS, 
     * el cual devuelve un cursor con los estados y los valores de salida:
     * @return respuesta normalizada en un objeto  ListarEstadosResponseDto
     * @throws PlataformaBaseException si ocurre un error de integración o de ejecución del SP
     */
    ListarEstadosResponseDto listar() throws PlataformaBaseException;
}