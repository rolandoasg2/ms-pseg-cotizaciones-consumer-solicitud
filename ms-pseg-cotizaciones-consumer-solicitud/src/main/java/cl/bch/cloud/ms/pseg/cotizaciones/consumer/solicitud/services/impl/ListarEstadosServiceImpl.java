package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarEstadosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarEstadosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarEstadosService;

/**
 * Implementación del servicio ListarEstadosService.
 *
 * - No requiere parámetros de entrada.
 * - Registra logs informativos y de depuración.
 * - Delegación directa al repositorio que invoca el procedimiento
 *   almacenado code PCSESPLISTARESTADOS.
 * - Si el repositorio retorna, se lanza una excepción
 *   controlada de tipo link PlataformaBaseException.
 */

@Service
public class ListarEstadosServiceImpl implements ListarEstadosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarEstadosServiceImpl.class);

    private final ListarEstadosRepository repository;

    public ListarEstadosServiceImpl(final ListarEstadosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarEstadosResponseDto listar() throws PlataformaBaseException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando estados de solicitud");
        }
        final ListarEstadosResponseDto r = repository.listar();
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_ESTADOS_SIN_RESP");
        }
        return r;
    }
}
