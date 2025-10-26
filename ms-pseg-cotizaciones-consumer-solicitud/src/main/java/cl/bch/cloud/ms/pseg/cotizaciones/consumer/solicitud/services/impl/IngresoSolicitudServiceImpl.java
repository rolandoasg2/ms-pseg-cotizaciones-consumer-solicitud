package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresoSolicitudRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresoSolicitudService;


/**
 * Implementación del procedimiento pcseSPIngresoSolicitud.
 * - Valida parámetros de entrada mínimos (no nulos).
 * - Registra eventos en logs sin exponer información sensible del JSON.
 * - Procesa la solicitud desde el JSON recibido y genera un ID.
 * - Retorna estado general y detalle de creación; en caso de error, se informa mediante vcEstadoCreacion.
 */


@Service
public class IngresoSolicitudServiceImpl implements IngresoSolicitudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresoSolicitudServiceImpl.class);
    private final IngresoSolicitudRepository repository;

    public IngresoSolicitudServiceImpl(final IngresoSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public IngresoSolicitudResponseDto ingresar(final IngresoSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        // === Validaciones principales ===
        if (req == null) throw new IllegalArgumentException("request requerido");
        if (isBlank(req.getP_id_usuario())) throw new IllegalArgumentException("p_id_usuario requerido");
        if (isBlank(req.getP_tipo_usuario())) throw new IllegalArgumentException("p_tipo_usuario requerido");

        if (req.getContratante() == null) {
            throw new IllegalArgumentException("contratante requerido");
        }

        if (isBlank(req.getContratante().getRut_contratante())) {
            throw new IllegalArgumentException("contratante.rut_contratante requerido");
        }

        // === Logging (sin exponer datos sensibles) ===
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info(
                "IngresoSolicitud svc p_id_usuario='{}' tipo_usuario='{}' rut_contratante='{}'",
                safe(req.getP_id_usuario()),
                safe(req.getP_tipo_usuario()),
                maskRut(req.getContratante().getRut_contratante())
            );
        }

        // === Llamada al repositorio ===
        final IngresoSolicitudResponseDto r = repository.ingresar(req);

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_INGRESO_SOLICITUD_SIN_RESP");
        }

        return r;
    }

    private static String maskRut(String rut) {
        if (isBlank(rut)) return null;
        if (rut.length() <= 4) return "***";
        return rut.replaceAll("(\\d{2})\\d{3}\\.\\d{3}-(\\w)", "$1.***.***-$2");
	}

	// === Utilitarios internos ===
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String safe(String v) { return v == null ? null : v.replace("\r", "").replace("\n", ""); }
    
}
