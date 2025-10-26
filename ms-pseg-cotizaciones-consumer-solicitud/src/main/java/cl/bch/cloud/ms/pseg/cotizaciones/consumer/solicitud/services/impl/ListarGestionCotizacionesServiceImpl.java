package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarGestionCotizacionesRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarGestionCotizacionesService;

/*
 * =============================================================================
 * ServiceImpl: valida request (mínimo req != null) y delega al Repository.
 * La normalización (codigo/mensaje) se realiza en el Repository.
 * =============================================================================
 */
@Service
public class ListarGestionCotizacionesServiceImpl implements ListarGestionCotizacionesService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarGestionCotizacionesServiceImpl.class);

    private final ListarGestionCotizacionesRepository repository;

    public ListarGestionCotizacionesServiceImpl(final ListarGestionCotizacionesRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarGestionCotizacionesResponseDto listar(final ListarGestionCotizacionesRequestDto req)
            throws PlataformaBaseException {

        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (isBlank(req.getP_id_usuario())) {
            throw new IllegalArgumentException("p_id_usuario requerido");
        }
        if (isBlank(req.getP_tipo_usuario())) {
            throw new IllegalArgumentException("p_tipo_usuario requerido");
        }
        final String tipo = req.getP_tipo_usuario().trim();

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("ListarGestionCotizaciones svc id_usuario=*** tipo={}", tipo);
        }

        final ListarGestionCotizacionesResponseDto r = repository.listar(req);
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_GESTION_COT_SIN_RESP");
        }
        return r;
    }

    private static boolean isBlank(final String v) { return v == null || v.trim().isEmpty(); }
}
