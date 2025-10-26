package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarGestionSolicitudesService;

/**
 * =============================================================================
 * Controller   : ListarGestionSolicitudesController
 * Endpoint     : POST /cotizaciones/listarGestionSolicitudes
 * Descripción  : Invoca el SP pcseSPListarGestionSolicitudes y retorna sus OUT.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarGestionSolicitudesController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarGestionSolicitudesController.class);

    private final ListarGestionSolicitudesService service;

    public ListarGestionSolicitudesController(final ListarGestionSolicitudesService service) {
        this.service = service;
    }

    @PostMapping(path = "/listarGestionSolicitudes", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarGestionSolicitudesResponseDto> listar(
            @Valid @RequestBody final ListarGestionSolicitudesRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarGestionSolicitudes");
        }
        final ListarGestionSolicitudesResponseDto resp = service.listar(request);
        return ResponseEntity.ok(resp);
    }
}
