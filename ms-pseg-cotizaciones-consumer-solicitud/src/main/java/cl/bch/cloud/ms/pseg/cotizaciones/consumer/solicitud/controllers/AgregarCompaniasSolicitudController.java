package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AgregarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AgregarCompaniasSolicitudService;

/**
 * =============================================================================
 * Controller   : AgregarCompaniasSolicitudController
 * Endpoint     : POST /cotizaciones/agregarCompaniasSolicitud
 * Descripción  : Asocia una compañía a una solicitud para cotización.
 * Normas       :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - HTTP 200 siempre; el "código" de negocio va en el body (200/400).
 * =============================================================================
 *
 * PMD FIX:
 *  - AvoidDuplicateLiterals: literales de path y media type extraídos a constantes.
 *  - CommentDefaultAccessModifier: constantes con modificador de acceso explícito (private).
 *  - AtLeastOneConstructor: constructor público explícito (ya presente).
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = AgregarCompaniasSolicitudController.MEDIA_JSON)
public class AgregarCompaniasSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AgregarCompaniasSolicitudController.class);

    // PMD FIX: AvoidDuplicateLiterals + CommentDefaultAccessModifier — usar constantes privadas
    private static final String MEDIA_JSON = MediaType.APPLICATION_JSON_VALUE;

    private final AgregarCompaniasSolicitudService service;

    /** Constructor para inyección de dependencias (PMD: AtLeastOneConstructor). */
    public AgregarCompaniasSolicitudController(final AgregarCompaniasSolicitudService service) {
        this.service = service;
    }

    @PostMapping(path = "/agregarCompaniasSolicitud", consumes = MEDIA_JSON)
    public ResponseEntity<AgregarCompaniasSolicitudResponseDto> agregar(
            @Valid @RequestBody final AgregarCompaniasSolicitudRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("agregarCompaniasSolicitud - init");
        }

        final AgregarCompaniasSolicitudResponseDto resp = service.agregar(request);
        
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("agregarCompaniasSolicitud - end");
        }
        
        return ResponseEntity.ok(resp); // HTTP 200 siempre; código de negocio en body
    }
}
