package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio para enviar las cotizaciones de una solicitud a las compañías.
 * Valida parámetros de entrada y delega en el repositorio.
 *
 * Nota PMD:
 * - No declaramos unchecked exceptions (IllegalArgumentException) en el throws.
 */
public interface EnviarSolicitudCompaniasService {

    /**
     * Envía las cotizaciones a las compañías para la solicitud indicada.
     *
     * @param req request con p_id_solicitud, p_id_usuario, p_tipo_usuario.
     * @return respuesta normalizada según vcEstado/vcEstadoCreacion.
     * @throws PlataformaBaseException ante errores de integración/SP.
     */
    EnviarSolicitudCompaniasResponseDto enviar(EnviarSolicitudCompaniasRequestDto req)
            throws PlataformaBaseException;
}
