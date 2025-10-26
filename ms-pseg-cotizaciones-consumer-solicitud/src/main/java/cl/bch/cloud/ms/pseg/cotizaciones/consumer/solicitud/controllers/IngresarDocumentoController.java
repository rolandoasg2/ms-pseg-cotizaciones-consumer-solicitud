package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresarDocumentoService;

/**
 * =============================================================================
 * Controller   : IngresarDocumentoController
 * Endpoint     : POST /cotizaciones/ingresarDocumento
 * Descripción  : Ingresa un documento adjunto a una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - Errores de negocio: SIEMPRE HTTP 200 (codigo en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class IngresarDocumentoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarDocumentoController.class);

    private final IngresarDocumentoService service;

    public IngresarDocumentoController(final IngresarDocumentoService service) {
        this.service = service;
    }

    @PostMapping(path = "/ingresarDocumento", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngresarDocumentoResponseDto> ingresar(
            @Valid @RequestBody final IngresarDocumentoRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/ingresarDocumento");
        }
 

        final IngresarDocumentoResponseDto resp = service.ingresar(request);
        return ResponseEntity.ok(resp);
    }

    /*
    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String safeLen(String v) {
        return (v == null) ? "null" : ("len=" + v.length());
    }*/
}
