package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarGestionSolicitudesRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarGestionSolicitudesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ListarGestionSolicitudesServiceImpl implements ListarGestionSolicitudesService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarGestionSolicitudesServiceImpl.class);

    private final ListarGestionSolicitudesRepository repository;

    public ListarGestionSolicitudesServiceImpl(final ListarGestionSolicitudesRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarGestionSolicitudesResponseDto listar(final ListarGestionSolicitudesRequestDto req)
            throws PlataformaBaseException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (isBlank(req.getP_id_usuario()))  throw new IllegalArgumentException("p_id_usuario requerido");
        if (isBlank(req.getP_tipo_usuario())) throw new IllegalArgumentException("p_tipo_usuario requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listar gestión de solicitudes");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("listar p_id_usuario={} p_tipo_usuario={}",
                    mask(req.getP_id_usuario()), safe(req.getP_tipo_usuario()));
        }

        return repository.ejecutar(req.getP_id_usuario(), req.getP_tipo_usuario());
    }

    private static boolean isBlank(final String s) { return s == null || s.trim().isEmpty(); }
    private static String mask(final String v) {
        if (v == null || v.isBlank()) return null;
        final int n = v.length();
        return n <= 4 ? "***" : ("***" + v.substring(n - 4));
    }
    private static String safe(final String v) {
        if (v == null) return null;
        return v.replaceAll("[\\r\\n\\t]", " ").trim();
    }
}
