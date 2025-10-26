package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EnviarSolicitudCoordinadoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EnviarSolicitudCoordinadoService;

/**
 * ServiceImpl sin normalización (la realiza el RepositoryImpl).
 * Valida insumos y delega al repositorio.
 */
@Service
public class EnviarSolicitudCoordinadoServiceImpl implements EnviarSolicitudCoordinadoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnviarSolicitudCoordinadoServiceImpl.class);

    private final EnviarSolicitudCoordinadoRepository repository;

    public EnviarSolicitudCoordinadoServiceImpl(final EnviarSolicitudCoordinadoRepository repository) {
        this.repository = repository;
    }

    @Override
    public EnviarSolicitudCoordinadoResponseDto enviar(final EnviarSolicitudCoordinadoRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        final String idUsuario = trim(req.getP_id_usuario());
        if (isBlank(idUsuario)) throw new IllegalArgumentException("p_id_usuario requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Enviar solicitud a coordinador (negocio)");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("enviarSolicitudCoordinador p_id_solicitud={}", maskId(req.getP_id_solicitud()));
        }

        final EnviarSolicitudCoordinadoResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(), idUsuario
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_ENVIAR_SOL_COORD_SIN_RESP");
        }
        return r;
    }

    private static String trim(String v) { return v == null ? null : v.trim(); }
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
