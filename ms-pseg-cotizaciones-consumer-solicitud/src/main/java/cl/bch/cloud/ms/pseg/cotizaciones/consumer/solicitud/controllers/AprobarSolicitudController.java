package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AprobarSolicitudService;

/**
 * Controller: /cotizaciones/aprobarSolicitud
 * Errores de negocio: SIEMPRE HTTP 200; el 'codigo' va en el body.
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class AprobarSolicitudController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AprobarSolicitudController.class);

    private final AprobarSolicitudService service;

    public AprobarSolicitudController(final AprobarSolicitudService service) {
        this.service = service;
    }

    @PostMapping(path = "/aprobarSolicitud", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AprobarSolicitudResponseDto> aprobar(@Valid @RequestBody final AprobarSolicitudRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/aprobarSolicitud");
        }
 
        final AprobarSolicitudResponseDto resp = service.aprobar(request);
        return ResponseEntity.ok(resp);
    }

    //private static String maskId(Long id) {
     //   if (id == null) return null;
      //  final String s = id.toString();
      //  return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    //}
}
