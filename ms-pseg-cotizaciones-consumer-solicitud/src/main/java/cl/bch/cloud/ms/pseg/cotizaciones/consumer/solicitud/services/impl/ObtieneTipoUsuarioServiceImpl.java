package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ObtieneTipoUsuarioRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ObtieneTipoUsuarioService;

/**
 * Implementación del servicio ObtieneTipoUsuario.
 * - Valida request.
 * - Loguea INFO/DEBUG con sanitización.
 * - Delegación al repositorio.
 */
@Service
public class ObtieneTipoUsuarioServiceImpl implements ObtieneTipoUsuarioService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ObtieneTipoUsuarioServiceImpl.class);

    private final ObtieneTipoUsuarioRepository repository;

    public ObtieneTipoUsuarioServiceImpl(final ObtieneTipoUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public ObtieneTipoUsuarioResponseDto obtener(final ObtieneTipoUsuarioRequestDto req) throws PlataformaBaseException {
        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getIdPerfil() == null || req.getIdPerfil().isBlank()) {
            throw new IllegalArgumentException("p_id_perfil requerido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Obteniendo tipo de usuario por perfil");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("obtieneTipoUsuario p_id_perfil={}", maskStr(req.getIdPerfil()));
        }

        final ObtieneTipoUsuarioResponseDto response = repository.obtener(req.getIdPerfil());
        if (response == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_OBTIENE_TIPO_USUARIO_SIN_RESP");
        }
        return response;
    }

    /** Enmascara strings dejando visibles solo las últimas 4 posiciones. */
    private static String maskStr(final String s) {
        if (s == null) return null;
        final String t = s.trim();
        return t.length() <= 4 ? "***" : ("***" + t.substring(t.length() - 4));
    }
}
