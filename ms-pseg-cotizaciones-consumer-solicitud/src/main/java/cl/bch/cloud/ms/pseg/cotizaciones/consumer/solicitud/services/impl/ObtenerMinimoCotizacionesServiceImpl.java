package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ObtenerMinimoCotizacionesRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ObtenerMinimoCotizacionesService;

/**
 * ServiceImpl: validación mínima + logging + delegación.
 */
@Service
public class ObtenerMinimoCotizacionesServiceImpl implements ObtenerMinimoCotizacionesService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ObtenerMinimoCotizacionesServiceImpl.class);

    private final ObtenerMinimoCotizacionesRepository repository;

    public ObtenerMinimoCotizacionesServiceImpl(final ObtenerMinimoCotizacionesRepository repository) {
        this.repository = repository;
    }

    @Override
    public ObtenerMinimoCotizacionesResponseDto obtenerMinimo(final ObtenerMinimoCotizacionesRequestDto req)
            throws PlataformaBaseException {
        if (req == null || req.getIdSolicitud() == null) {
            throw new IllegalArgumentException("p_id_solicitud requerido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Obteniendo mínimo de cotizaciones");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("obtenerMinimo p_id_solicitud={}", maskId(req.getIdSolicitud()));
        }

        return repository.obtenerMinimo(req.getIdSolicitud());
    }

    // ===================== Utils =====================
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
