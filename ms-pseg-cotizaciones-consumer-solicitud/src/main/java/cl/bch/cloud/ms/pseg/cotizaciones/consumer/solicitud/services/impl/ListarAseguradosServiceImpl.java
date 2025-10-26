package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarAseguradosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarAseguradosService;


/**
 * Implementación del servicio ListarAsegurados.
 * 
 * - Valida el request (null checks mínimos).
 * - Loguea en INFO/DEBUG sin exponer datos sensibles.
 * - Delegación al repositorio; si este retorna null, se levanta excepción controlada.
 * - Normaliza código y mensaje si el repositorio no los asigna.
 */
@Service
public class ListarAseguradosServiceImpl implements ListarAseguradosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarAseguradosServiceImpl.class);

    private final ListarAseguradosRepository repository;

    public ListarAseguradosServiceImpl(final ListarAseguradosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarAseguradosResponseDto listar(final ListarAseguradosRequestDto req)
            throws PlataformaBaseException {

        // === Validaciones mínimas ===
        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getIdSolicitud() == null) {
            throw new IllegalArgumentException("p_id_solicitud requerido");
        }

        // === Logging ===
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando asegurados asociados a solicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("listarAsegurados p_id_solicitud={}", maskId(req.getIdSolicitud()));
        }

        // === Llamada al repositorio ===
        final ListarAseguradosResponseDto response = repository.listar(req.getIdSolicitud());
        if (response == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_ASEGURADOS_SIN_RESP");
        }

        // === Normalización BCH ===
        if (response.getCodigo() <= 0) {
            response.setCodigo("OK".equalsIgnoreCase(response.getVcEstado()) ? 200 : 400);
        }
        if (response.getMensaje() == null || response.getMensaje().isBlank()) {
            if ("OK".equalsIgnoreCase(response.getVcEstado())) {
                response.setMensaje("OK");
            } else {
                String detalle = response.getVcEstadoCreacion();
                response.setMensaje((detalle != null && !detalle.isBlank()) ? detalle : "ERROR EN SP");
            }
        }

        return response;
    }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(final Long id) {
        if (id == null) {
            return null;
        }
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}