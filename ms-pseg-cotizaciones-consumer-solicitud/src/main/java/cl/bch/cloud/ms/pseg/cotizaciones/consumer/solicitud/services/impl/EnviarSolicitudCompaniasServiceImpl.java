package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EnviarSolicitudCompaniasRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EnviarSolicitudCompaniasService;

/**
 * =============================================================================
 * ServiceImpl : EnviarSolicitudCompaniasServiceImpl
 * Responsabilidad:
 *  - Validar request
 *  - NO modificar el case de p_tipo_usuario (se respeta tal cual llega)
 *  - Delegar en repository
 * =============================================================================
 */
@Service
public class EnviarSolicitudCompaniasServiceImpl implements EnviarSolicitudCompaniasService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnviarSolicitudCompaniasServiceImpl.class);

    private final EnviarSolicitudCompaniasRepository repository;

    public EnviarSolicitudCompaniasServiceImpl(final EnviarSolicitudCompaniasRepository repository) {
        this.repository = repository;
    }

    @Override
    public EnviarSolicitudCompaniasResponseDto enviar(final EnviarSolicitudCompaniasRequestDto req)
            throws PlataformaBaseException {

        // ===== Validaciones mínimas =====
        if (req == null || req.getIdSolicitud() == null) {
            throw new IllegalArgumentException("p_id_solicitud requerido");
        }
        if (isBlank(req.getIdUsuario())) {
            throw new IllegalArgumentException("p_id_usuario requerido");
        }
        if (isBlank(req.getTipoUsuario())) {
            throw new IllegalArgumentException("p_tipo_usuario requerido");
        }

        // ===== Respeta el case del tipo de usuario (solo trim), SIN toUpperCase() =====
        final String tipo = req.getTipoUsuario().trim();

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Enviando solicitud a compañías");
        }
        // Logs para verificar exactamente lo que llega
        LOGGER.warn("[SRV ] IN p_id_solicitud={}, p_id_usuario='{}', p_tipo_usuario='{}'",
                maskId(req.getIdSolicitud()), safe(req.getIdUsuario()), tipo);

        // Delegar en repository tal cual (sin mayusculizar)
        return repository.ejecutar(req.getIdSolicitud(), req.getIdUsuario(), tipo);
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
