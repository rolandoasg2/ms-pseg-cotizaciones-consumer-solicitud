package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.DetalleSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.DetalleSolicitudService;

@Service
public class DetalleSolicitudServiceImpl implements DetalleSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DetalleSolicitudServiceImpl.class);

    private final DetalleSolicitudRepository repository;

    public DetalleSolicitudServiceImpl(final DetalleSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public DetalleSolicitudResponseDto obtenerDetalleSolicitud(final DetalleSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("DetalleSolicitud svc id_solicitud={}", maskId(req.getP_id_solicitud()));
        }

        final DetalleSolicitudResponseDto r = repository.detallar(req.getP_id_solicitud());
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_DETALLE_SOLICITUD_SIN_RESP");
        }
        return r;
    }

    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
