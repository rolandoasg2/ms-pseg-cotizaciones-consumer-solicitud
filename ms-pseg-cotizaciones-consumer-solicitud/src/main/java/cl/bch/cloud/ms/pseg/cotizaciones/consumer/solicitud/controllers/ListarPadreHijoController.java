package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarPadreHijoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

/**
 * =============================================================================
 * Controller   : ListarPadreHijoController
 * Endpoint     : POST /cotizaciones/listarPadreHijo
 * Descripción  : Lista hijos (PCSETLISTAHIJO) para un id_listapadre.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarPadreHijoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarPadreHijoController.class);

    private final ListarPadreHijoService service;

    public ListarPadreHijoController(final ListarPadreHijoService service) {
        this.service = service;
    }
    @Operation(
            summary = "listar padreHijo",
            description = "Invoca el procedimiento almacenado correspondiente y retorna lista PadreHijo.",
            responses = {
                @ApiResponse(responseCode = "200", description = "Operación exitosa",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(implementation = ListaProductosResponseDto.class))),
                @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
                @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
            }
        )

    @PostMapping(path = "/listarPadreHijo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarPadreHijoResponseDto> listar(@Valid @RequestBody final ListarPadreHijoRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarPadreHijo");
        }


        final ListarPadreHijoResponseDto resp = service.listar(request);

        return ResponseEntity.ok(resp);
    }
}
