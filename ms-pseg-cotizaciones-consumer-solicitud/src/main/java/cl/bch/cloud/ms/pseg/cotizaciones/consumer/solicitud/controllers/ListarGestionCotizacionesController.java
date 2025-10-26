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
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarGestionCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarGestionCotizacionesService;

/**
 * Controller: POST /cotizaciones/listarGestionCotizaciones
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Cotizaciones - Gestión", description = "Operaciones para gestión de cotizaciones")
public class ListarGestionCotizacionesController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarGestionCotizacionesController.class);

    private final ListarGestionCotizacionesService service;

    public ListarGestionCotizacionesController(final ListarGestionCotizacionesService service) {
        this.service = service;
    }

    @Operation(
        summary = "Listar gestión de cotizaciones",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ListarGestionCotizacionesResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/listarGestionCotizaciones", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarGestionCotizacionesResponseDto> listar(
            @Valid @RequestBody final ListarGestionCotizacionesRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarGestionCotizaciones");
        }
 

        final ListarGestionCotizacionesResponseDto resp = service.listar(request);
        return ResponseEntity.ok(resp);
    }
}
