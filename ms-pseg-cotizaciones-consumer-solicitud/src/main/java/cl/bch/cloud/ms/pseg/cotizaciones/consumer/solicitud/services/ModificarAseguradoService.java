// src/main/java/com/plataformasemi/cotizaciones/service/ModificarAseguradoService.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface ModificarAseguradoService {
    ModificarAseguradoResponseDto modificar(ModificarAseguradoRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException;
}
