package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarTipoCuentaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarTipoCuentaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarTipoCuentaService;

/**
 * ServiceImpl: valida y delega. La normalización la hace el RepositoryImpl.
 */
@Service
public class ListarTipoCuentaServiceImpl implements ListarTipoCuentaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarTipoCuentaServiceImpl.class);

    private final ListarTipoCuentaRepository repository;

    public ListarTipoCuentaServiceImpl(final ListarTipoCuentaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarTipoCuentaResponseDto listar() throws PlataformaBaseException, IllegalArgumentException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listar tipos de cuenta");
        }
        final ListarTipoCuentaResponseDto r = repository.listar();
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_TIPO_CUENTA_SIN_RESP");
        }
        return r;
    }
}
