/*
 * =============================================================================
 * ServiceImpl : ListarBancoServiceImpl
 * Rol         : Delegar al repositorio y manejar respuesta nula.
 * =============================================================================
 */
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBancoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarBancoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarBancoService;

@Service
public class ListarBancoServiceImpl implements ListarBancoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarBancoServiceImpl.class);

    private final ListarBancoRepository repository;

    public ListarBancoServiceImpl(final ListarBancoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarBancoResponseDto listar() throws PlataformaBaseException, IllegalArgumentException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando bancos (sin parámetros)");
        }

        final ListarBancoResponseDto resp = repository.listar();
        if (resp == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_BANCOS_SIN_RESP");
        }
        return resp;
    }
}
