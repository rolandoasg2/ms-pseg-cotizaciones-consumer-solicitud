package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import java.util.List;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

public interface IngresarMateriaAseguradaRepository {

    IngresarMateriaAseguradaResponseDto ejecutar(Long p_id_solicitud,
                                                 Long p_id_rubro,
                                                 Long p_id_tipo_seguro,
                                                 List<IngresarMateriaAseguradaItemDto> items)
            throws PlataformaBaseException;
}
