package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminarCompaniasSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminarCompaniasSolicitudService;

/**
 * Servicio de aplicación: valida la entrada y delega en el repositorio.
 * La normalización de la respuesta la realiza el RepositoryImpl.
 */
@Service
public class EliminarCompaniasSolicitudServiceImpl implements EliminarCompaniasSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarCompaniasSolicitudServiceImpl.class);

    private final EliminarCompaniasSolicitudRepository repository;

    public EliminarCompaniasSolicitudServiceImpl(final EliminarCompaniasSolicitudRepository repository) {
        this.repository = repository;
    }

    /**
     * Ejecuta la eliminación de compañías asociadas a una solicitud.
     *
     * @param req DTO de entrada (validado)
     * @return respuesta normalizada desde el SP
     * @throws PlataformaBaseException si ocurre un error al invocar el SP
     */
    @Override
    public EliminarCompaniasSolicitudResponseDto eliminar(final EliminarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException {

        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getIdSolicitud() == null) {
            throw new IllegalArgumentException("p_id_solicitud requerido");
        }
        if (req.getIdCompaniaSeguro() == null) {
            throw new IllegalArgumentException("p_id_compania_seguro requerido");
        }
        if (isBlank(req.getIdUsuario())) {
            throw new IllegalArgumentException("p_id_usuario requerido");
        }
        if (isBlank(req.getTipoUsuario())) {
            throw new IllegalArgumentException("p_tipo_usuario requerido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Eliminando compañía asociada a solicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("eliminarCompaniasSolicitud p_id_solicitud={}, p_id_compania_seguro={}, p_tipo_usuario={}",
                    maskId(req.getIdSolicitud()),
                    maskId(req.getIdCompaniaSeguro()),
                    maskRole(req.getTipoUsuario()));
        }

        final EliminarCompaniasSolicitudResponseDto response = repository.eliminar(
                req.getIdSolicitud(),
                req.getIdCompaniaSeguro(),
                req.getIdUsuario(),
                req.getTipoUsuario()
        );

        if (response == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_ELIMINAR_COMPANIA_SOL_SIN_RESP");
        }
        return response;
    }

    /* ====================== Helpers (sin cambios de lógica) ====================== */

    private static boolean isBlank(final String v) {
        return v == null || v.isBlank();
    }

    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String maskRole(final String r) {
        if (r == null || r.isBlank()) return null;
        return r.substring(0, 1).toUpperCase() + "*";
    }
}
