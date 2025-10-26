package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarGestionSolicitudesRepository {
    /**
     * Invoca el SP pcseSPListarGestionSolicitudes.
     * @param p_id_usuario   IN
     * @param p_tipo_usuario IN
     */
    ListarGestionSolicitudesResponseDto ejecutar(String p_id_usuario, String p_tipo_usuario)
            throws PlataformaBaseException;
}
