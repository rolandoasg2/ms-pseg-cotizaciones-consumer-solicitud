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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCompaniasResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EnviarSolicitudCompaniasService;

/**
 * =============================================================================
 * Controller   : EnviarSolicitudCompaniasController
 * Endpoint     : POST /cotizaciones/enviarSolicitudCompanias
 * Descripción  : Envía las cotizaciones de una solicitud a las compañías.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización si aplica.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Documentación OpenAPI en endpoints públicos.
 * =============================================================================
 */
@RestController
@Validated
@Tag(name = "Cotizaciones", description = "Operaciones para envío de solicitudes a compañías")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class EnviarSolicitudCompaniasController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnviarSolicitudCompaniasController.class);

    private final EnviarSolicitudCompaniasService service;

    public EnviarSolicitudCompaniasController(final EnviarSolicitudCompaniasService service) {
        this.service = service;
    }

    @Operation(
        summary = "Enviar solicitud a compañías",
        description = "Actualiza el estado de las cotizaciones de la solicitud y las envía a las compañías seleccionadas.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = EnviarSolicitudCompaniasResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/enviarSolicitudCompanias", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EnviarSolicitudCompaniasResponseDto> enviar(
            @Valid @RequestBody final EnviarSolicitudCompaniasRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/enviarSolicitudCompanias");
        }

        final EnviarSolicitudCompaniasResponseDto resp = service.enviar(request);
        return ResponseEntity.ok(resp); // HTTP 200 siempre; negocio via 'codigo'
    }
}
