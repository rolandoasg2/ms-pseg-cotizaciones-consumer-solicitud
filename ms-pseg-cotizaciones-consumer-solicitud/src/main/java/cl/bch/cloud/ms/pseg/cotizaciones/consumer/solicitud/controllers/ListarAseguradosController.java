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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarAseguradosService;
/**
 * =============================================================================
 * Controller   : ListarAseguradosController
 * Endpoint     : POST /cotizaciones/listarAsegurados
 * Descripción  : Lista los asegurados asociados a una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización si aplica.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Documentación OpenAPI en endpoints públicos.
 * =============================================================================
 */
@RestController
@Validated
@Tag(name = "Asegurados", description = "Operaciones para listar asegurados por solicitud")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarAseguradosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarAseguradosController.class);

    private final ListarAseguradosService service;

    public ListarAseguradosController(final ListarAseguradosService service) {
        this.service = service;
    }

    @Operation(
        summary = "Listar asegurados",
        description = "Invoca el procedimiento almacenado correspondiente y retorna los asegurados asociados a la solicitud indicada.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ListarAseguradosResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/listarAsegurados", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarAseguradosResponseDto> listar(
            @Valid @RequestBody final ListarAseguradosRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarAsegurados");
        }

        final ListarAseguradosResponseDto resp = service.listar(request);
        return ResponseEntity.ok(resp);
    }
}
