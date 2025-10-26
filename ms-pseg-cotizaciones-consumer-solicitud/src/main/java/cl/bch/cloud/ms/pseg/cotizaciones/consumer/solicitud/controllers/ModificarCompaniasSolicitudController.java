package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarCompaniasSolicitudService;

/**
 * =============================================================================
 * Controller   : ModificarCompaniasSolicitudController
 * Endpoint     : POST /cotizaciones/modificarCompaniasSolicitud
 * Descripción  : Modifica el detalle de una compañía asociada a una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - HTTP 200 siempre; el código de negocio viaja en el body.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ModificarCompaniasSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarCompaniasSolicitudController.class);

    private final ModificarCompaniasSolicitudService service;

    public ModificarCompaniasSolicitudController(final ModificarCompaniasSolicitudService service) {
        this.service = service;
    }

    @PostMapping(path = "/modificarCompaniasSolicitud", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ModificarCompaniasSolicitudResponseDto> modificar(
            @Valid @RequestBody final ModificarCompaniasSolicitudRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/modificarCompaniasSolicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("modificarCompaniasSolicitud p_id_solicitud={}, p_id_compania_seguro={}",
                    maskId(req.getP_id_solicitud()), maskId(req.getP_id_compania_seguro()));
        }

        final ModificarCompaniasSolicitudResponseDto resp = service.modificar(req);
        return ResponseEntity.ok(resp);
    }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
