package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminarDocumentosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminarDocumentosService;

/**
 * ServiceImpl con validaciones y manejo de respuesta nula del repositorio.
 * (Patrón ConsultaDocumentosServiceImpl)
 */
@Service
public class EliminarDocumentosServiceImpl implements EliminarDocumentosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarDocumentosServiceImpl.class);

    private final EliminarDocumentosRepository repository;

    public EliminarDocumentosServiceImpl(final EliminarDocumentosRepository repository) {
        this.repository = repository;
    }

    @Override
    public EliminarDocumentosResponseDto eliminar(final EliminarDocumentosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_corr_documento() == null || req.getP_corr_documento() <= 0)
            throw new IllegalArgumentException("p_corr_documento requerido (> 0)");
        if (req.getP_fecha_modificacion() == null)
            throw new IllegalArgumentException("p_fecha_modificacion requerido");
        if (isBlank(req.getP_usuario_modificacion()))
            throw new IllegalArgumentException("p_usuario_modificacion requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Eliminando documento adjunto");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("eliminarDocumento p_id_solicitud={}, corr={}",
                    maskId(req.getP_id_solicitud()), maskId(req.getP_corr_documento()));
        }

        final EliminarDocumentosResponseDto r = repository.eliminar(
                req.getP_id_solicitud(),
                req.getP_corr_documento(),
                req.getP_fecha_modificacion(),   // ⇨ OffsetDateTime
                req.getP_usuario_modificacion()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_ELIMINAR_DOCUMENTOS_SIN_RESP");
        }

        return r;
    }

    // ==== Utils ====
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
