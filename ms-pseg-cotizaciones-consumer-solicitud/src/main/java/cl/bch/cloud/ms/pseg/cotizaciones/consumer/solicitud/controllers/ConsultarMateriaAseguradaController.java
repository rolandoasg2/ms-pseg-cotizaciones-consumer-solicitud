package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ConsultarMateriaAseguradaService;



/**
 * =============================================================================
 * Controller   : ConsultarMateriaAseguradaController
 * Endpoint     : POST /cotizaciones/consultarMateriaAsegurada
 * Descripción  : Lista la materia asegurada para solicitud/rubro/tipo seguro.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ConsultarMateriaAseguradaController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultarMateriaAseguradaController.class);

    private final ConsultarMateriaAseguradaService service;

    public ConsultarMateriaAseguradaController(final ConsultarMateriaAseguradaService service) {
        this.service = service;
    }

    @PostMapping(path = "/consultarMateriaAsegurada", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConsultarMateriaAseguradaResponseDto> consultar(
            @Valid @RequestBody final ConsultarMateriaAseguradaRequestDto request) {

        // INFO sin datos de negocio
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/consultarMateriaAsegurada");
        }


        final ConsultarMateriaAseguradaResponseDto resp = service.consultarMateriaAsegurada(request);

        // Clave: SIEMPRE HTTP 200; el negocio va en resp.codigo
        return ResponseEntity.ok(resp);
    }


}
