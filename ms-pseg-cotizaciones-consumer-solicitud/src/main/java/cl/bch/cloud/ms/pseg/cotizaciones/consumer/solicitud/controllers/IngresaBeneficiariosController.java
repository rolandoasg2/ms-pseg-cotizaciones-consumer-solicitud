package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresaBeneficiariosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresaBeneficiariosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresaBeneficiariosService;

/**
 * =============================================================================
 * Controller   : IngresaBeneficiariosController
 * Endpoint     : POST /cotizaciones/ingresarBeneficiario
 * Descripción  : Ingresa un beneficiario asociado a una solicitud.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class IngresaBeneficiariosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresaBeneficiariosController.class);

    private final IngresaBeneficiariosService service;

    public IngresaBeneficiariosController(final IngresaBeneficiariosService service) {
        this.service = service;
    }

    @PostMapping(path = "/ingresarBeneficiario", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngresaBeneficiariosResponseDto> ingresar(
            @Valid @RequestBody final IngresaBeneficiariosRequestDto request) {

        // INFO sin datos de negocio
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/ingresarBeneficiario");
        }


        final IngresaBeneficiariosResponseDto resp = service.ingresar(request);

        // >>> Cambio clave: SIEMPRE HTTP 200 para errores de negocio <<<
        return ResponseEntity.ok(resp);
    }

}
