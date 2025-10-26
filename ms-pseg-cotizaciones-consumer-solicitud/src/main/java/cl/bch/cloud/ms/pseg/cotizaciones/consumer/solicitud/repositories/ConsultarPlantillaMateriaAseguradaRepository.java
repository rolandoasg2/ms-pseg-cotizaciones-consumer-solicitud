package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP pcseSPConsultarPlantillaMateriaAsegurada.
 */
public interface ConsultarPlantillaMateriaAseguradaRepository {

    /**
     * Consulta la plantilla por rubro y tipo de seguro.
     *
     * @param idRubro       (JSON: p_id_rubro)
     * @param idTipoSeguro  (JSON: p_id_tipo_seguro)
     * @return respuesta normalizada
     * @throws PlataformaBaseException error de integración/SP
     */
    ConsultarPlantillaMateriaAseguradaResponseDto consultar(Long idRubro, Long idTipoSeguro)
            throws PlataformaBaseException;
}
