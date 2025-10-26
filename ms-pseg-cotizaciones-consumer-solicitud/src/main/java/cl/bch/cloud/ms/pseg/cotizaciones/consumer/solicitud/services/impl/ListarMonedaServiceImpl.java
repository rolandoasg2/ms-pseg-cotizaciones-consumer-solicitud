package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMonedaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarMonedaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarMonedaService;

/**
 * Implementación del servicio Listar Moneda.
 *
 * - No requiere parámetros de entrada.
 * - Registra logs informativos y de depuración.
 * - Delegación directa al repositorio que invoca el procedimiento
 *   almacenado.
 * - Si el repositorio retorna, se lanza una excepción
 *   controlada de tipo link PlataformaBaseException.
 */

@Service
public class ListarMonedaServiceImpl implements ListarMonedaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarMonedaServiceImpl.class);

    private final ListarMonedaRepository repository;

    public ListarMonedaServiceImpl(final ListarMonedaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarMonedaResponseDto listar() throws PlataformaBaseException, IllegalArgumentException {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listar monedas");
        }

        final ListarMonedaResponseDto r = repository.listar();
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_MONEDA_SIN_RESP");
        }
        return r;
    }
}
