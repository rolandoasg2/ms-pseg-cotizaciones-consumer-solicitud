package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ListarSolicitudesRepository {
    ListarSolicitudesResponseDto listar(String p_id_usuario, String p_fecha_ddMMyyyy, String p_tipo_usuario)
            throws PlataformaBaseException;
}
