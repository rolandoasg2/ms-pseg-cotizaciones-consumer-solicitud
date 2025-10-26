package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresarAseguradoService;

/**
 * =============================================================================
 * Controller   : IngresarAseguradoController
 * Endpoint     : POST /cotizaciones/ingresarAsegurado
 * Descripción  : Ingresa un asegurado asociado a una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización si aplica.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Documentación OpenAPI en endpoints públicos.
 * =============================================================================
 */
@RestController
@Validated
@Tag(name = "Asegurados", description = "Operaciones para gestionar asegurados")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class IngresarAseguradoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarAseguradoController.class);

    private final IngresarAseguradoService service;

    public IngresarAseguradoController(final IngresarAseguradoService service) {
        this.service = service;
    }

    @Operation(
        summary = "Ingresar asegurado",
        description = "Invoca el procedimiento almacenado correspondiente para ingresar un asegurado.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = IngresarAseguradosResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/ingresarAsegurado", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngresarAseguradosResponseDto> ingresar(
            @Valid @RequestBody final IngresarAseguradoRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/ingresarAsegurado");
        }

        final IngresarAseguradosResponseDto resp = service.ingresar(request);
        return ResponseEntity.ok(resp); // HTTP 200 siempre; negocio via 'codigo'
    }
}
