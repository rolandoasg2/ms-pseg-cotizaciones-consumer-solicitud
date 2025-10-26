package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar pcseSPEnviarSolicitudCoordinador.
 * Devuelve el ResponseDto ya normalizado (codigo/mensaje).
 */
public interface EnviarSolicitudCoordinadoRepository {

    EnviarSolicitudCoordinadoResponseDto ejecutar(Long p_id_solicitud,
                                                  String p_id_usuario)
            throws PlataformaBaseException;
}
