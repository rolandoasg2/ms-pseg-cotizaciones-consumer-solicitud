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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtenerMinimoCotizacionesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ObtenerMinimoCotizacionesService;

/**
 * =============================================================================
 * Controller   : ObtenerMinimoCotizacionesController
 * Endpoint     : POST /cotizaciones/obtenerMinimoCotizaciones
 * Descripción  : Obtiene el número mínimo de cotizaciones necesario para enviar solicitudes a compañías.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización si aplica.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Documentación OpenAPI en endpoints públicos.
 * =============================================================================
 */
@RestController
@Validated
@Tag(name = "Cotizaciones", description = "Operaciones de consulta de parámetros de cotización")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ObtenerMinimoCotizacionesController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ObtenerMinimoCotizacionesController.class);

    private final ObtenerMinimoCotizacionesService service;

    public ObtenerMinimoCotizacionesController(final ObtenerMinimoCotizacionesService service) {
        this.service = service;
    }

    @Operation(
        summary = "Obtener mínimo de cotizaciones",
        description = "Retorna el número mínimo de cotizaciones exigidas para poder enviar la solicitud a compañías.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ObtenerMinimoCotizacionesResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/obtenerMinimoCotizaciones", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ObtenerMinimoCotizacionesResponseDto> obtener(
            @Valid @RequestBody final ObtenerMinimoCotizacionesRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/obtenerMinimoCotizaciones");
        }

        final ObtenerMinimoCotizacionesResponseDto resp = service.obtenerMinimo(request);
        return ResponseEntity.ok(resp); // HTTP 200 siempre; negocio via 'codigo'
    }
}
