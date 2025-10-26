package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EnviarSolicitudCoordinadoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EnviarSolicitudCoordinadoService;

/**
 * =============================================================================
 * Controller   : EnviarSolicitudCoordinadoController
 * Endpoint     : POST /cotizaciones/enviarSolicitudCoordinador
 * Descripción  : Aprueba una solicitud para enviarla al coordinador.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class EnviarSolicitudCoordinadoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnviarSolicitudCoordinadoController.class);

    private final EnviarSolicitudCoordinadoService service;

    public EnviarSolicitudCoordinadoController(final EnviarSolicitudCoordinadoService service) {
        this.service = service;
    }

    @PostMapping(path = "/enviarSolicitudCoordinador", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EnviarSolicitudCoordinadoResponseDto> enviar(@Valid @RequestBody final EnviarSolicitudCoordinadoRequestDto request) {
        LOGGER.info("POST /cotizaciones/enviarSolicitudCoordinador recibido");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Payload (sanitizado): p_id_solicitud={}, p_id_usuario=***",
                    request.getP_id_solicitud());
        }
        final EnviarSolicitudCoordinadoResponseDto resp = service.enviar(request);
        return ResponseEntity.ok(resp); // HTTP 200 siempre; 'codigo' en body
    }
}
