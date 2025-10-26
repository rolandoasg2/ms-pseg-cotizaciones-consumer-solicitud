package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarSolicitudesRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarSolicitudesService;

@Service
public class ListarSolicitudesServiceImpl implements ListarSolicitudesService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarSolicitudesServiceImpl.class);
    private final ListarSolicitudesRepository repository;

    public ListarSolicitudesServiceImpl(final ListarSolicitudesRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarSolicitudesResponseDto listar(final ListarSolicitudesRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (isBlank(req.getP_id_usuario())) throw new IllegalArgumentException("p_id_usuario requerido");
        if (isBlank(req.getP_fecha())) throw new IllegalArgumentException("p_fecha requerido (dd/MM/yyyy)");
        if (isBlank(req.getP_tipo_usuario())) throw new IllegalArgumentException("p_tipo_usuario requerido ('E'|'C'|'S')");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando solicitudes"); // sin datos sensibles en INFO
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("listarSolicitudes idUsuario={} fecha={} tipo={}",
                    maskTail(sanitizeForLogging(req.getP_id_usuario())),
                    sanitizeForLogging(req.getP_fecha()),
                    sanitizeForLogging(req.getP_tipo_usuario()));
        }

        final ListarSolicitudesResponseDto r = repository.listar(
                req.getP_id_usuario().trim(),
                req.getP_fecha().trim(),
                req.getP_tipo_usuario().trim()
        );
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_SOLICITUDES_SIN_RESP");
        }

        // Normalización sin pisar 400 del repo
        if (r.getCodigo() <= 0) {
            if ("OK".equalsIgnoreCase(r.getVcEstado())) {
                r.setCodigo(200);
                if (isBlank(r.getMensaje())) r.setMensaje("OK");
            } else {
                r.setCodigo(400);
                if (isBlank(r.getMensaje())) {
                    r.setMensaje(!isBlank(r.getVcEstadoCreacion()) ? r.getVcEstadoCreacion() : "ERROR EN SP");
                }
            }
        } else if (isBlank(r.getMensaje())) {
            r.setMensaje("OK".equalsIgnoreCase(r.getVcEstado())
                    ? "OK"
                    : (!isBlank(r.getVcEstadoCreacion()) ? r.getVcEstadoCreacion() : "ERROR EN SP"));
        }
        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }

    private static String maskTail(String v) {
        if (v == null) return null;
        return v.length() <= 4 ? "***" : ("***" + v.substring(v.length() - 4));
    }

    /** Sanitiza para logs (CWE-117). */
    private static String sanitizeForLogging(String input) {
        if (input == null) return null;
        String s = input.replaceAll("[\\r\\n\\t]", " ").replaceAll("\\p{Cntrl}", "");
        if (s.length() > 200) s = s.substring(0, 200) + "…";
        return s;
    }
}
