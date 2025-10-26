package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMonedaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarMonedaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

/**
 * =============================================================================
 * Controller   : ListarMonedaController
 * Endpoint     : GET /cotizaciones/listarMoneda
 * Descripción  : Lista las monedas disponibles para cotizaciones.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarMonedaController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarMonedaController.class);
    private final ListarMonedaService service;

    public ListarMonedaController(final ListarMonedaService service) {
        this.service = service;
    }
    
    @Operation(
            summary = "Listar productos",
            description = "Invoca el procedimiento almacenado correspondiente y retorna los productos vigentes por rubro.",
            responses = {
                @ApiResponse(responseCode = "200", description = "Operación exitosa",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(implementation = ListaProductosResponseDto.class))),
                @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
                @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
            }
        )

    @GetMapping(path = "/listarMoneda")
    public ResponseEntity<ListarMonedaResponseDto> listar() {
        // INFO sin datos de negocio
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarMoneda");
        }

        final ListarMonedaResponseDto resp = service.listar();

        // >>> SIEMPRE HTTP 200 para errores de negocio <<<
        return ResponseEntity.ok(resp);
    }
}