package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.AgregarCompaniasSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AgregarCompaniasSolicitudService;

/**
 * ServiceImpl con validaciones y delegación al repository.
 * La normalización {codigo,mensaje} la hace el RepositoryImpl.
 */
@Service
public class AgregarCompaniasSolicitudServiceImpl implements AgregarCompaniasSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AgregarCompaniasSolicitudServiceImpl.class);

    private final AgregarCompaniasSolicitudRepository repository;

    public AgregarCompaniasSolicitudServiceImpl(final AgregarCompaniasSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public AgregarCompaniasSolicitudResponseDto agregar(final AgregarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_id_compania_seguro() == null) throw new IllegalArgumentException("p_id_compania_seguro requerido");
        if (isBlank(req.getP_id_usuario())) throw new IllegalArgumentException("p_id_usuario requerido");
        if (isBlank(req.getP_tipo_usuario())) throw new IllegalArgumentException("p_tipo_usuario requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Agregando compañía a solicitud");
        }

        final AgregarCompaniasSolicitudResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(),
                req.getP_id_compania_seguro(),
                req.getP_detalle_solicitud_cotizacion(),
                req.getP_id_usuario(),
                req.getP_tipo_usuario()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_AGREGAR_COMPANIAS_SOLICITUD_SIN_RESP");
        }
        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
}
