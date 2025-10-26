package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP pcseSPListaProductos.
 */
public interface ListaProductosRepository {

    /**
     * Lista productos (tipos de seguro) para un rubro.
     *
     * @param idRubro identificador del rubro (JSON: p_id_rubro)
     * @return respuesta normalizada
     * @throws PlataformaBaseException error de integración/SP
     */
    ListaProductosResponseDto listar(Long idRubro) throws PlataformaBaseException;
}
