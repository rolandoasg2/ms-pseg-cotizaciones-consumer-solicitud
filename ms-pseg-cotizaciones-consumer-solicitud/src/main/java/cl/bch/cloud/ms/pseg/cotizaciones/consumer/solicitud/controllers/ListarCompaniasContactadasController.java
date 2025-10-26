package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasContactadasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarCompaniasContactadasService;

/**
 * =============================================================================
 * Controller   : ListarCompaniasContactadasController
 * Endpoint     : POST /cotizaciones/listarCompaniasContactadas
 * Descripción  : Lista compañías contactadas por solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - HTTP 200 siempre; código de negocio en el body.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarCompaniasContactadasController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarCompaniasContactadasController.class);

    private final ListarCompaniasContactadasService service;

    public ListarCompaniasContactadasController(final ListarCompaniasContactadasService service) {
        this.service = service;
    }

    @PostMapping(path = "/listarCompaniasContactadas", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarCompaniasContactadasResponseDto> listar(
            @Valid @RequestBody final ListarCompaniasContactadasRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarCompaniasContactadas");
        }

        final ListarCompaniasContactadasResponseDto resp = service.listar(request);
        return ResponseEntity.ok(resp);
    }
}
