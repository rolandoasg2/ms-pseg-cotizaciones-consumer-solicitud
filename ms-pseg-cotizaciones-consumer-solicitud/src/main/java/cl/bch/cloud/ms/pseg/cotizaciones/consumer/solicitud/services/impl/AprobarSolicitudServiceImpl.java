package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.AprobarSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AprobarSolicitudService;

@Service
public class AprobarSolicitudServiceImpl implements AprobarSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AprobarSolicitudServiceImpl.class);

    private final AprobarSolicitudRepository repository;

    public AprobarSolicitudServiceImpl(final AprobarSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public AprobarSolicitudResponseDto aprobar(final AprobarSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_id_usuario())) throw new IllegalArgumentException("p_id_usuario requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("AprobarSolicitud svc id_solicitud={} id_usuario=***",
                    maskId(req.getP_id_solicitud()));
        }

        final AprobarSolicitudResponseDto r = repository.aprobar(req);
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_APROBAR_SOLICITUD_SIN_RESP");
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
