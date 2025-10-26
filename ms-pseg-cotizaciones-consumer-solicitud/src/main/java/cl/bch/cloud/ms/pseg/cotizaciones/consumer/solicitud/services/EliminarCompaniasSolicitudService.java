package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio de aplicación para la eliminación de compañías asociadas a una solicitud.
 * <p>
 * Cumple PMD:
 * <ul>
 *   <li>No declara excepciones no verificadas en la firma
 *       (regla: AvoidUncheckedExceptionsInSignatures).</li>
 *   <li>Incluye comentarios de clase y método (regla: CommentRequired).</li>
 * </ul>
 * </p>
 */
public interface EliminarCompaniasSolicitudService {

    /**
     * Ejecuta la operación de eliminación de compañías de una solicitud.
     *
     * @param req DTO de entrada (validado a nivel controller/service)
     * @return respuesta normalizada desde el repositorio/SP
     * @throws PlataformaBaseException si ocurre un error al invocar el SP o de negocio
     */
    EliminarCompaniasSolicitudResponseDto eliminar(EliminarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException;
}
