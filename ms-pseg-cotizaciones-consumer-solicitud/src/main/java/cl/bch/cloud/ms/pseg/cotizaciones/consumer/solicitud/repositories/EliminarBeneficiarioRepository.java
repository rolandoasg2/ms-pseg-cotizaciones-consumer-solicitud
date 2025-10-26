// repository/EliminarBeneficiarioRepository.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface EliminarBeneficiarioRepository {
    EliminarBeneficiarioResponseDto ejecutar(Long p_id_solicitud, String p_rut_beneficiario) throws PlataformaBaseException;
}
