package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresaBeneficiariosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresaBeneficiariosResponseDto;

public interface IngresaBeneficiariosService {
    IngresaBeneficiariosResponseDto ingresar(IngresaBeneficiariosRequestDto request);
}
