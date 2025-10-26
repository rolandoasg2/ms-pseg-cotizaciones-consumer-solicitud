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
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresoSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresoSolicitudService;

/**
 * =============================================================================
 * Controller   : IngresoSolicitudController
 * Endpoint     : POST /cotizaciones/ingresoSolicitud
 * Descripción  : Inserta una solicitud a partir de un JSON (p_json).
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@Validated
@Tag(name = "Solicitudes", description = "Operaciones para ingreso de solicitudes")
@RequestMapping(path = "/cotizaciones", produces = IngresoSolicitudController.MEDIA_JSON)
public class IngresoSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresoSolicitudController.class);

    // PMD FIX: AvoidDuplicateLiterals + CommentDefaultAccessModifier → constante privada explícita
    private static final String MEDIA_JSON = MediaType.APPLICATION_JSON_VALUE;  // PMD FIX

    private final IngresoSolicitudService service;

    /** Constructor para inyección de dependencias (PMD: AtLeastOneConstructor). */
    public IngresoSolicitudController(final IngresoSolicitudService service) {
        this.service = service;
    }

    @Operation(
        summary = "Ingresar solicitud",
        description = "Invoca el procedimiento almacenado pcseSPIngresoSolicitud y retorna el resultado de la operación.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Operación exitosa",
                content = @Content(
                    mediaType = MEDIA_JSON,
                    schema = @Schema(implementation = IngresoSolicitudResponseDto.class)
                )
            ),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/ingresoSolicitud", consumes = MEDIA_JSON)
    public ResponseEntity<IngresoSolicitudResponseDto> ingresar(
            @Valid @RequestBody final IngresoSolicitudRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("ingresoSolicitud - init");
        }

        final IngresoSolicitudResponseDto resp = service.ingresar(request);

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("ingresoSolicitud - end");
        }

        return ResponseEntity.ok(resp); // HTTP 200 siempre; código de negocio en body
    }
}
