// src/main/java/com/plataformasemi/cotizaciones/controller/DetalleSolicitudController.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DetalleSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.DetalleSolicitudService;

/**
 * =============================================================================
 * Controller   : DetalleSolicitudController
 * Endpoint     : POST /cotizaciones/detalle-solicitud
 * Descripción  : Obtiene el detalle de una solicitud (contratante, rubro, tipo
 *                de seguro, asegurados, beneficiarios, documentos, observaciones).
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class DetalleSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DetalleSolicitudController.class);

    private final DetalleSolicitudService service;

    public DetalleSolicitudController(final DetalleSolicitudService service) {
        this.service = service;
    }

    @PostMapping(path = "/detalleSolicitud", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DetalleSolicitudResponseDto> detalle(@Valid @RequestBody final DetalleSolicitudRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/detalleSolicitud");
        }


        final DetalleSolicitudResponseDto resp = service.obtenerDetalleSolicitud(request);
        return ResponseEntity.status(resp.getCodigo()).body(resp);
    }

}
