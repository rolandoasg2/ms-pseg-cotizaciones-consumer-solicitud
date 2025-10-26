package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioResponseDto;

public interface EliminarBeneficiarioService {
    EliminarBeneficiarioResponseDto eliminar(EliminarBeneficiarioRequestDto request);
}
