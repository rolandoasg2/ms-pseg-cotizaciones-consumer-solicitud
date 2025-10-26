package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresarDocumentoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresarDocumentoService;

/**
 * ServiceImpl con validaciones básicas; normalización la hace el RepositoryImpl.
 */
@Service
public class IngresarDocumentoServiceImpl implements IngresarDocumentoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarDocumentoServiceImpl.class);

    private final IngresarDocumentoRepository repository;

    public IngresarDocumentoServiceImpl(final IngresarDocumentoRepository repository) {
        this.repository = repository;
    }

    @Override
    public IngresarDocumentoResponseDto ingresar(final IngresarDocumentoRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_id_documento_adjunto())) throw new IllegalArgumentException("p_id_documento_adjunto requerido");
        if (isBlank(req.getP_documento_principal())) throw new IllegalArgumentException("p_documento_principal requerido");
        if (isBlank(req.getP_ruta_documento_origen())) throw new IllegalArgumentException("p_ruta_documento_origen requerido");
        if (isBlank(req.getP_ruta_documento_destino())) throw new IllegalArgumentException("p_ruta_documento_destino requerido");
        if (isBlank(req.getP_fecha_creacion())) throw new IllegalArgumentException("p_fecha_creacion requerido");
        if (isBlank(req.getP_usuario_creacion())) throw new IllegalArgumentException("p_usuario_creacion requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Ingresando documento adjunto");
        }

        final IngresarDocumentoResponseDto r = repository.ingresar(
                req.getP_id_solicitud(),
                req.getP_id_documento_adjunto(),
                req.getP_documento_principal(),
                req.getP_ruta_documento_origen(),
                req.getP_ruta_documento_destino(),
                req.getP_fecha_creacion(),
                req.getP_usuario_creacion()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_INGRESAR_DOC_SIN_RESP");
        }
        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
}
