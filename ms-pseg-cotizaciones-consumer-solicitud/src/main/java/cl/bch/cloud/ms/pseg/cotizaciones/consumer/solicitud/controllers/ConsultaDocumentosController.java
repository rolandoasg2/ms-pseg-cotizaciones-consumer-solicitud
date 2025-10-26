package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ConsultaDocumentosService;

/**
 * =============================================================================
 * Controller   : ConsultaDocumentosController
 * Endpoint     : POST /cotizaciones/consultaDocumentos
 * Descripción  : Lista documentos adjuntos asociados a una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ConsultaDocumentosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultaDocumentosController.class);

    private final ConsultaDocumentosService service;

    public ConsultaDocumentosController(final ConsultaDocumentosService service) {
        this.service = service;
    }

    @PostMapping(path = "/consultarDocumentos", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConsultaDocumentosResponseDto> consultar(
            @Valid @RequestBody final ConsultaDocumentosRequestDto request) {
        // INFO sin datos de negocio
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/consultarDocumentos");
        }

        final ConsultaDocumentosResponseDto resp = service.consultar(request);

        // >>> Cambio clave: SIEMPRE HTTP 200 para errores de negocio <<<
        return ResponseEntity.ok(resp);
    }


}
