package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.DevolverSolicitudService;

/**
 * Controller: /cotizaciones/devolverSolicitud
 * Errores de negocio: HTTP 200 con 'codigo' en body.
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class DevolverSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DevolverSolicitudController.class);

    private final DevolverSolicitudService service;

    public DevolverSolicitudController(final DevolverSolicitudService service) {
        this.service = service;
    }

    @PostMapping(path = "/devolverSolicitud", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DevolverSolicitudResponseDto> devolver(@Valid @RequestBody final DevolverSolicitudRequestDto request) {
        if (LOGGER.isInfoEnabled()) LOGGER.info("POST /cotizaciones/devolverSolicitud");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("payload: p_id_solicitud={}, p_id_usuario=***, p_tipo_usuario={}",
                    maskId(request.getP_id_solicitud()), request.getP_tipo_usuario());
        }
        final DevolverSolicitudResponseDto resp = service.devolver(request);
        return ResponseEntity.ok(resp);
    }

    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
