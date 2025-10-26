// src/main/java/com/plataformasemi/cotizaciones/repository/ModificarAseguradoRepository.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ModificarAseguradoRepository {

    ModificarAseguradoResponseDto ejecutar(
            Long   p_id_solicitud,
            String p_rut_asegurado,
            String p_nombre_razon_social_asegurado,
            String p_mail_asegurado,
            String p_telefono_asegurado,
            String p_region_asegurado,
            String p_ciudad_asegurado,
            String p_comuna_asegurado,
            String p_direccion_asegurado,
            String p_numero_dir_asegurado,
            String p_departamento_block_asegurado,
            String p_casa_asegurado,
            String p_usuario_modificacion
    ) throws PlataformaBaseException;
}
