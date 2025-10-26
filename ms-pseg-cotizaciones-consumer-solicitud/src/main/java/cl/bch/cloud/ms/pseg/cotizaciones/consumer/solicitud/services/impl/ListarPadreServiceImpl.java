package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarPadreRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarPadreService;

/**
 * Implementación del servicio ListarEstadosService.
 *
 * - No requiere parámetros de entrada.
 * - Registra logs informativos y de depuración.
 * - Delegación directa al repositorio que invoca el procedimiento
 *   almacenado.
 * - Si el repositorio retorna, se lanza una excepción
 *   controlada de tipo link PlataformaBaseException.
 */

@Service
public class ListarPadreServiceImpl implements ListarPadreService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarPadreServiceImpl.class);

    private final ListarPadreRepository repository;

    public ListarPadreServiceImpl(final ListarPadreRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarPadreResponseDto listar() throws PlataformaBaseException, IllegalArgumentException {

        // No hay request que validar (SP sin IN). Solo trazabilidad.
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando registros de Listar Padre");
        }

        final ListarPadreResponseDto r = repository.listar();
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_PADRE_SIN_RESP");
        }

        return r;
    }
}
