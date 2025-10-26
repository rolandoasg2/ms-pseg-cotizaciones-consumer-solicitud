package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.AprobarCotizacionRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AprobarCotizacionService;

/**
 * =============================================================================
 * ServiceImpl : AprobarCotizacionServiceImpl
 * Responsabilidad:
 *   - Validación mínima del request.
 *   - Logging INFO/DEBUG con máscara.
 *   - Delegación al repositorio.
 * =============================================================================
 */
@Service
public class AprobarCotizacionServiceImpl implements AprobarCotizacionService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AprobarCotizacionServiceImpl.class);

    private final AprobarCotizacionRepository repository;

    public AprobarCotizacionServiceImpl(final AprobarCotizacionRepository repository) {
        this.repository = repository;
    }

    @Override
    public AprobarCotizacionResponseDto aprobar(final AprobarCotizacionRequestDto req)
            throws PlataformaBaseException {

        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getP_id_solicitud() == null) {
            throw new IllegalArgumentException("p_id_solicitud requerido");
        }
        if (req.getP_id_compania_seguro() == null) {
            throw new IllegalArgumentException("p_id_compania_seguro requerido");
        }
        if (isBlank(req.getP_id_usuario())) {
            throw new IllegalArgumentException("p_id_usuario requerido");
        }
        if (isBlank(req.getP_tipo_usuario())) {
            throw new IllegalArgumentException("p_tipo_usuario requerido");
        }
        final String tipo = req.getP_tipo_usuario().trim().toUpperCase();
        if (!("E".equals(tipo) || "C".equals(tipo) || "S".equals(tipo))) {
            throw new IllegalArgumentException("p_tipo_usuario inválido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Aprobando cotización");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("aprobar p_id_solicitud={} p_id_compania_seguro={} p_id_usuario={} p_tipo_usuario={}",
                    maskId(req.getP_id_solicitud()),
                    maskId(req.getP_id_compania_seguro()),
                    safe(req.getP_id_usuario()),
                    tipo);
        }

        return repository.aprobar(req);
    }

    // ===================== Utils =====================
    private static boolean isBlank(final String s) {
        return s == null || s.trim().isEmpty();
    }
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String safe(final String v) {
        if (v == null) return null;
        return v.replaceAll("[\\r\\n]+", " ").trim();
    }
}
