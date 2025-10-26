package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresarMateriaAseguradaService;

/**
 * =============================================================================
 * Controller   : IngresarMateriaAseguradaController
 * Endpoint     : POST /cotizaciones/ingresarMateriaAsegurada
 * Descripción  : Inserta materia asegurada para una solicitud/rubro/tipo seguro.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - HTTP 200 siempre; el "código" de negocio va en el body (200/400).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class IngresarMateriaAseguradaController {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarMateriaAseguradaController.class);

    private final IngresarMateriaAseguradaService service;

    public IngresarMateriaAseguradaController(final IngresarMateriaAseguradaService service) {
        this.service = service;
    }

    @PostMapping(path = "/ingresarMateriaAsegurada", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngresarMateriaAseguradaResponseDto> ingresar(
            @Valid @RequestBody final IngresarMateriaAseguradaRequestDto request) {

    	
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/ingresarMateriaAsegurada");
        }


        final IngresarMateriaAseguradaResponseDto response = service.ingresar(request);
        return ResponseEntity.ok(response);
    }
}
