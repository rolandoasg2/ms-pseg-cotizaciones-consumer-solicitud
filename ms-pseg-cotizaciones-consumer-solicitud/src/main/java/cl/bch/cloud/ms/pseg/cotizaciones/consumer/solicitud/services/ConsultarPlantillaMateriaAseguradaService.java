package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ConsultarPlantillaMateriaAseguradaService {

    ConsultarPlantillaMateriaAseguradaResponseDto consultar(ConsultarPlantillaMateriaAseguradaRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
