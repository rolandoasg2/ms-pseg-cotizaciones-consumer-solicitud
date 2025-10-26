package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio de consulta de productos (tipos de seguros) por rubro.
 * Valida parámetros de entrada y delega en el repositorio.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */

public interface ListarAseguradosService {
    ListarAseguradosResponseDto listar(ListarAseguradosRequestDto req) throws PlataformaBaseException;
}
