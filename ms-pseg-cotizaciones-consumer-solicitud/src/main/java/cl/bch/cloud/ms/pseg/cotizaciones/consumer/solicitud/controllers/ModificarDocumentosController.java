package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarDocumentosService;

/**
 * =============================================================================
 * Controller   : ModificarDocumentosController
 * Endpoint     : POST /cotizaciones/modificarDocumentos
 * Descripción  : Modifica un documento adjunto de una solicitud y registra histórico.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ModificarDocumentosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarDocumentosController.class);

    private final ModificarDocumentosService service;

    public ModificarDocumentosController(final ModificarDocumentosService service) {
        this.service = service;
    }

    @PostMapping(path = "/modificarDocumentos", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ModificarDocumentosResponseDto> modificar(@Valid @RequestBody final ModificarDocumentosRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/modificarDocumentos");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("modificarDocumentos p_id_solicitud={}, p_corr_documento={}, p_id_documento_adjunto={}",
                    maskId(request.getP_id_solicitud()),
                    maskId(request.getP_corr_documento()),
                    maskText(request.getP_id_documento_adjunto()));
        }

        final ModificarDocumentosResponseDto resp = service.modificar(request);
        return ResponseEntity.status(resp.getCodigo()).body(resp);
    }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return null;
        return v.length() <= 3 ? "***" : (v.substring(0,1) + "***");
    }
}
