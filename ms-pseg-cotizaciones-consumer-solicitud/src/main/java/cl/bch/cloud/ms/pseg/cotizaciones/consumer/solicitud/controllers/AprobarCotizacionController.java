package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.AprobarCotizacionResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.AprobarCotizacionService;

/**
 * Controller: /cotizaciones/aprobarCotizacion
 * Errores de negocio: SIEMPRE HTTP 200; el 'codigo' va en el body.
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class AprobarCotizacionController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AprobarCotizacionController.class);

    private final AprobarCotizacionService service;

    public AprobarCotizacionController(final AprobarCotizacionService service) {
        this.service = service;
    }

    @PostMapping(path = "/aprobarCotizacion", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AprobarCotizacionResponseDto> aprobar(@Valid @RequestBody final AprobarCotizacionRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/aprobarCotizacion");
        }


        final AprobarCotizacionResponseDto resp = service.aprobar(request);
        return ResponseEntity.ok(resp);
    }


}
