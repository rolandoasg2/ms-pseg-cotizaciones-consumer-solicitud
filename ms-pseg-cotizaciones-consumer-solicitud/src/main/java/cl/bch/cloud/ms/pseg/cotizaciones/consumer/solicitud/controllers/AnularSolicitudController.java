package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AnularSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AnularSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AnularSolicitudService;

/**
 * Controller: /cotizaciones/anularSolicitud
 * Errores de negocio: HTTP 200 con 'codigo' en body.
 *
 * PMD FIX:
 *  - AvoidDuplicateLiterals: se extraen paths y media type a constantes.
 *  - CommentDefaultAccessModifier: constantes con modificador explícito (private).
 *  - AtLeastOneConstructor: constructor público explícito (ya presente).
 */
@RestController
@RequestMapping(path = AnularSolicitudController.BASE_PATH,
                produces = AnularSolicitudController.MEDIA_JSON)
public class AnularSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AnularSolicitudController.class);

    // PMD FIX: AvoidDuplicateLiterals + CommentDefaultAccessModifier — usar constantes privadas
    private static final String BASE_PATH = "/cotizaciones";
    private static final String ENDPOINT_ANULAR = "/anularSolicitud";
    private static final String MEDIA_JSON = MediaType.APPLICATION_JSON_VALUE;

    private final AnularSolicitudService service;

    /** Constructor para inyección de dependencias. */
    public AnularSolicitudController(final AnularSolicitudService service) {
        this.service = service;
    }

    @PostMapping(path = ENDPOINT_ANULAR, consumes = MEDIA_JSON)
    public ResponseEntity<AnularSolicitudResponseDto> anular(
            @Valid @RequestBody final AnularSolicitudRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST {}{}", BASE_PATH, ENDPOINT_ANULAR); // reutiliza constantes
        }

        final AnularSolicitudResponseDto resp = service.anular(request);
        return ResponseEntity.ok(resp);
    }
}
