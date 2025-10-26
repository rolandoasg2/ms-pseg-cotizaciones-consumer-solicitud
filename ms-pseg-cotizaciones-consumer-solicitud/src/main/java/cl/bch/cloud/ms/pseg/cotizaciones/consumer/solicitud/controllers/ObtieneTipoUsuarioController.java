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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ObtieneTipoUsuarioService;

/**
 * =============================================================================
 * Controller   : ObtieneTipoUsuarioController
 * Endpoint     : POST /cotizaciones/obtieneTipoUsuario
 * Descripción  : Obtiene el tipo de usuario (E/C/S/A) a partir del perfil.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización si aplica.
 *   - No exponer identificadores de negocio completos en logs.
 * =============================================================================
 */
@RestController
@Validated
@Tag(name = "Usuarios", description = "Obtención de tipo de usuario por perfil")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ObtieneTipoUsuarioController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ObtieneTipoUsuarioController.class);

    private final ObtieneTipoUsuarioService service;

    public ObtieneTipoUsuarioController(final ObtieneTipoUsuarioService service) {
        this.service = service;
    }

    @Operation(
        summary = "Obtiene tipo de usuario",
        description = "Invoca pcseSPObtieneTipoUsuario y retorna el tipo de usuario asociado al perfil.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ObtieneTipoUsuarioResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/obtieneTipoUsuario", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ObtieneTipoUsuarioResponseDto> obtener(@Valid @RequestBody final ObtieneTipoUsuarioRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/obtieneTipoUsuario");
        }
        final ObtieneTipoUsuarioResponseDto resp = service.obtener(request);
        return ResponseEntity.ok(resp);
    }
}
