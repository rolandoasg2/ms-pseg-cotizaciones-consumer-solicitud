package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ModificarBeneficiarioRepository {
    ModificarBeneficiarioResponseDto ejecutar(
            Long   p_id_solicitud,
            String p_rut_beneficiario,
            String p_nombre_razon_social_beneficiario,
            String p_mail_beneficiario,
            String p_telefono_beneficiario,
            String p_region_beneficiario,
            String p_ciudad_beneficiario,
            String p_comuna_beneficiario,
            String p_direccion_beneficiario,
            String p_numero_dir_beneficiario,
            String p_departamento_block_beneficiario,
            String p_casa_beneficiario,
            String p_usuario_modificacion
    ) throws PlataformaBaseException;
}
