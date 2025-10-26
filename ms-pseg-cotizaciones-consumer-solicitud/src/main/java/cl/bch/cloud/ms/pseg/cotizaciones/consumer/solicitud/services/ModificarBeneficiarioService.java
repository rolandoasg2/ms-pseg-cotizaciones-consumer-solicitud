package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioResponseDto;

public interface ModificarBeneficiarioService {
    ModificarBeneficiarioResponseDto modificar(ModificarBeneficiarioRequestDto request);
}
