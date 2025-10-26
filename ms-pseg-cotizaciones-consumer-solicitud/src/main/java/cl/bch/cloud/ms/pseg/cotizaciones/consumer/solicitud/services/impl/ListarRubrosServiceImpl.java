package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarRubrosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarRubrosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarRubrosService;

/**
 * ServiceImpl: delega al repositorio y valida respuesta no nula.
 */
@Service
public class ListarRubrosServiceImpl implements ListarRubrosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarRubrosServiceImpl.class);

    private final ListarRubrosRepository repository;

    public ListarRubrosServiceImpl(final ListarRubrosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarRubrosResponseDto listar() throws PlataformaBaseException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando rubros (sin parámetros)");
        }

        final ListarRubrosResponseDto resp = repository.listar();
        if (resp == null) {
            throw new PlataformaBaseException(
                    "Sin respuesta del SP pcseSPListaRubros", null, 500, "SP_LISTAR_RUBROS_SIN_RESP");
        }
        return resp;
    }
}
