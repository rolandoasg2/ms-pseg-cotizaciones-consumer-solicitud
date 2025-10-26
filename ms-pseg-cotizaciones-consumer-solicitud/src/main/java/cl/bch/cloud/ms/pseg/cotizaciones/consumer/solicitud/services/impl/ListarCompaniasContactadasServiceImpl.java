package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarCompaniasContactadasRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarCompaniasContactadasService;

/**
 * ServiceImpl con validaciones. La normalización la hace el RepositoryImpl.
 */
@Service
public class ListarCompaniasContactadasServiceImpl implements ListarCompaniasContactadasService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarCompaniasContactadasServiceImpl.class);

    private final ListarCompaniasContactadasRepository repository;

    public ListarCompaniasContactadasServiceImpl(final ListarCompaniasContactadasRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarCompaniasContactadasResponseDto listar(final ListarCompaniasContactadasRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listar compañías contactadas");
        }

        final ListarCompaniasContactadasResponseDto r = repository.listar(req.getP_id_solicitud());
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_COMPANIAS_CONTACTADAS_SIN_RESP");
        }
        return r;
    }
}