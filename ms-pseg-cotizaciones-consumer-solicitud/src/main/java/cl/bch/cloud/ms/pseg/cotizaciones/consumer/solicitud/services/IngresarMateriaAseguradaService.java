package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface IngresarMateriaAseguradaService {

    /**
     * Orquestación de validaciones + invocación a Repository.
     * Retorna el DTO estándar (código 200/400).
     */
    IngresarMateriaAseguradaResponseDto ingresar(IngresarMateriaAseguradaRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException;
}
