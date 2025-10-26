package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.DevolverSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.DevolverSolicitudService;

@Service
public class DevolverSolicitudServiceImpl implements DevolverSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DevolverSolicitudServiceImpl.class);
    private final DevolverSolicitudRepository repository;

    public DevolverSolicitudServiceImpl(final DevolverSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public DevolverSolicitudResponseDto devolver(final DevolverSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_id_usuario())) throw new IllegalArgumentException("p_id_usuario requerido");
        if (isBlank(req.getP_tipo_usuario())) throw new IllegalArgumentException("p_tipo_usuario requerido");
        if (isBlank(req.getP_observacion())) throw new IllegalArgumentException("p_observacion requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("DevolverSolicitud svc id_solicitud={} tipo_usuario={}",
                    maskId(req.getP_id_solicitud()), req.getP_tipo_usuario());
        }

        final DevolverSolicitudResponseDto r = repository.devolver(req);
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_DEVOLVER_SOLICITUD_SIN_RESP");
        }
        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
