package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMedioPagoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarMedioPagoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarMedioPagoService;

/**
 * ServiceImpl con validaciones y manejo de respuesta nula del repositorio.
 */
@Service
public class ListarMedioPagoServiceImpl implements ListarMedioPagoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarMedioPagoServiceImpl.class);

    private final ListarMedioPagoRepository repository;

    public ListarMedioPagoServiceImpl(final ListarMedioPagoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarMedioPagoResponseDto listar() throws PlataformaBaseException, IllegalArgumentException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando medios de pago");
        }

        final ListarMedioPagoResponseDto r = repository.listar();
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_MEDIO_PAGO_SIN_RESP");
        }
        return r;
    }
}
