package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarEstadosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarEstadosService;


/**
 * =============================================================================
 * Controller   : ListarEstadosController
 * Endpoint     : GET /cotizaciones/listarEstado
 * Descripción  : Lista los estados de solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */

@RestController
@Validated
@Tag(name = "Estados", description = "Operaciones para listar estados de solicitud")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)

public class ListarEstadosController {


private static final Logger LOGGER = LoggerFactory.getLogger(ListarEstadosController.class);

    private final ListarEstadosService service;

    public ListarEstadosController(final ListarEstadosService service) {
        this.service = service;
    }

    @Operation(
        summary = "Listar estados de solicitud",
        description = "Invoca el procedimiento almacenado correspondiente y retorna los estados vigentes.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ListarEstadosResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @GetMapping(path = "/listarEstado", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarEstadosResponseDto> listar() {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarEstado");
        }

        final ListarEstadosResponseDto resp = service.listar();

        // Clave BCH: SIEMPRE HTTP 200; el código de negocio va en el body
        return ResponseEntity.ok(resp);
    }

}
