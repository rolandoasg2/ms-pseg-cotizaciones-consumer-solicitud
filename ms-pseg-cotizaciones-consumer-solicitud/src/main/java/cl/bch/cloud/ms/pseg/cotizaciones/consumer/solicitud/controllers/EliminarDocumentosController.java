package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminarDocumentosService;

/**
 * =============================================================================
 * Controller   : EliminarDocumentosController
 * Endpoint     : POST /cotizaciones/eliminarDocumentos
 * Descripción  : Elimina un documento adjunto de una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - HTTP 200 siempre; el "código" de negocio va en el body (200/400).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class EliminarDocumentosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarDocumentosController.class);

    private final EliminarDocumentosService service;

    public EliminarDocumentosController(final EliminarDocumentosService service) {
        this.service = service;
    }

    @PostMapping("/eliminarDocumentos")
    public ResponseEntity<EliminarDocumentosResponseDto> eliminar(
            @Valid @RequestBody EliminarDocumentosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {
        
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/eliminarDocumentos");
        }

        final EliminarDocumentosResponseDto resp = service.eliminar(req);

        // HTTP 200 siempre; el status de negocio va en resp.codigo/resp.mensaje
        return ResponseEntity.ok(resp);
    }


}
