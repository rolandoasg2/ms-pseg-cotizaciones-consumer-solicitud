package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarCompaniasSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarCompaniasSolicitudService;

/** ServiceImpl: valida y delega. */
@Service
public class ModificarCompaniasSolicitudServiceImpl implements ModificarCompaniasSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarCompaniasSolicitudServiceImpl.class);

    private final ModificarCompaniasSolicitudRepository repository;

    public ModificarCompaniasSolicitudServiceImpl(final ModificarCompaniasSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public ModificarCompaniasSolicitudResponseDto modificar(final ModificarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_id_compania_seguro() == null) throw new IllegalArgumentException("p_id_compania_seguro requerido");
        if (isBlank(req.getP_detalle_solicitud_cotizacion())) throw new IllegalArgumentException("p_detalle_solicitud_cotizacion requerido");
        if (isBlank(req.getP_id_usuario())) throw new IllegalArgumentException("p_id_usuario requerido");
        if (isBlank(req.getP_tipo_usuario())) throw new IllegalArgumentException("p_tipo_usuario requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Modificando compañía asociada a solicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("modificarCompaniasSolicitud p_id_solicitud={}, p_id_compania_seguro={}",
                    maskId(req.getP_id_solicitud()), maskId(req.getP_id_compania_seguro()));
        }

        final ModificarCompaniasSolicitudResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(),
                req.getP_id_compania_seguro(),
                req.getP_detalle_solicitud_cotizacion(),
                req.getP_id_usuario(),
                req.getP_tipo_usuario()
        );
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_MODIFICAR_COMPANIA_SOL_SIN_RESP");
        }
        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
