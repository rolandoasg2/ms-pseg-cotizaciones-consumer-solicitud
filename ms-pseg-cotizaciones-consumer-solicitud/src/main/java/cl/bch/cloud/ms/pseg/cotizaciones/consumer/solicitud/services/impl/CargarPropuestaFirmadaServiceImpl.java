package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.CargarPropuestaFirmadaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.CargarPropuestaFirmadaService;

/**
 * Implementación del servicio de carga de propuesta firmada.
 * Conserva la lógica existente: validaciones simples + delegación al repositorio.
 */
@Service
public class CargarPropuestaFirmadaServiceImpl implements CargarPropuestaFirmadaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CargarPropuestaFirmadaServiceImpl.class);

    private final CargarPropuestaFirmadaRepository repository;

    public CargarPropuestaFirmadaServiceImpl(final CargarPropuestaFirmadaRepository repository) {
        this.repository = repository;
    }

    @Override
    public CargarPropuestaFirmadaResponseDto cargar(final CargarPropuestaFirmadaRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        // Validaciones existentes (mismo comportamiento), ahora con llaves (PMD ControlStatementBraces)
        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getP_id_solicitud() == null) {
            throw new IllegalArgumentException("p_id_solicitud requerido");
        }
        if (isBlank(req.getP_id_usuario())) {
            throw new IllegalArgumentException("p_id_usuario requerido");
        }
        if (isBlank(req.getP_tipo_usuario())) {
            throw new IllegalArgumentException("p_tipo_usuario requerido");
        }
        if (isBlank(req.getP_id_propuesta_firmada())) {
            throw new IllegalArgumentException("p_id_propuesta_firmada requerido");
        }
        if (isBlank(req.getP_ruta_propuesta_firmada())) {
            throw new IllegalArgumentException("p_ruta_propuesta_firmada requerido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("[!dt dt.trace_id={},dt.span_id={}] CargarPropuestaFirmada svc id_solicitud={} id_usuario=***",
                    "", "", maskId(req.getP_id_solicitud()));
        }

        final CargarPropuestaFirmadaResponseDto response = repository.cargar(req);
        if (response == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_CARGAR_PROP_FIRMADA_SIN_RESP");
        }
        return response; // OnlyOneReturn cumplida
    }

    private static boolean isBlank(final String v) {
        return v == null || v.trim().isEmpty();
    }

    private static String maskId(final Long id) {
        if (id == null) {
            return null;
        }
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
