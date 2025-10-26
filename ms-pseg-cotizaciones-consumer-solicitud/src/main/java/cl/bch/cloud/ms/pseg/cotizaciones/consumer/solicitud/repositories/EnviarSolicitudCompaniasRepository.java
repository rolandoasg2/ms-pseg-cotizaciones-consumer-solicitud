package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasResponseDto;

public interface EnviarSolicitudCompaniasRepository {

    /**
     * Ejecuta el SP pcseSPEnviarSolicitudCompanias.
     * @param p_id_solicitud id de la solicitud
     * @param p_id_usuario   id del usuario
     * @param p_tipo_usuario tipo de usuario (perfil)
     * @return respuesta normalizada
     */
    EnviarSolicitudCompaniasResponseDto ejecutar(Long p_id_solicitud, String p_id_usuario, String p_tipo_usuario);
}
