package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.CargarPropuestaFirmadaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.CargarPropuestaFirmadaService;

/**
 * Controller: /cotizaciones/cargarPropuestaFirmada
 * Regla de negocio Banco: HTTP 200 siempre; el estado de negocio viaja en el body (codigo/mensaje).
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class CargarPropuestaFirmadaController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CargarPropuestaFirmadaController.class);

    private final CargarPropuestaFirmadaService service;

    public CargarPropuestaFirmadaController(final CargarPropuestaFirmadaService service) {
        this.service = service;
    }

    /**
     * Registra/actualiza la propuesta firmada asociada a una solicitud.
     * @param request payload con los parámetros del SP
     * @return respuesta estandarizada con codigo/mensaje y OUTs del SP
     * @throws PlataformaBaseException si ocurre un error controlado en la capa de repositorio
     */
    @PostMapping(path = "/cargarPropuestaFirmada", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CargarPropuestaFirmadaResponseDto> cargar(
            @Valid @RequestBody final CargarPropuestaFirmadaRequestDto request)
            throws PlataformaBaseException {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("[!dt dt.trace_id={},dt.span_id={}] POST /cotizaciones/cargarPropuestaFirmada", "", "");
        }

        final CargarPropuestaFirmadaResponseDto response = service.cargar(request);
        return ResponseEntity.ok(response);
    }
}
