package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio para ingresar un asegurado asociado a una solicitud.
 * Valida parámetros de entrada y delega en el repositorio.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */
public interface IngresarAseguradoService {

    /**
     * Ingresa un asegurado (invoca pcseSPIngresaAsegurados).
     *
     * @param req request con los parámetros p_* (JSON).
     * @return respuesta normalizada según vcEstado/vcEstadoCreacion.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    IngresarAseguradosResponseDto ingresar(IngresarAseguradoRequestDto req) throws PlataformaBaseException;
}
