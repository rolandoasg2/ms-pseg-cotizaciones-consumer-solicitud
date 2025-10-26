package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface AgregarCompaniasSolicitudRepository {
    AgregarCompaniasSolicitudResponseDto ejecutar(
            Long p_id_solicitud,
            Long p_id_compania_seguro,
            String p_detalle_solicitud_cotizacion,
            String p_id_usuario,
            String p_tipo_usuario
    ) throws PlataformaBaseException;
}
