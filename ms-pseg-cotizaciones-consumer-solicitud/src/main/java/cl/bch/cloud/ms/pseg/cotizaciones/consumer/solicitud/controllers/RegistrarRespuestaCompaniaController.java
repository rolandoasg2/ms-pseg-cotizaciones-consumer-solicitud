package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.RegistrarRespuestaCompaniaService;

@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class RegistrarRespuestaCompaniaController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(RegistrarRespuestaCompaniaController.class);

    private final RegistrarRespuestaCompaniaService service;

    public RegistrarRespuestaCompaniaController(final RegistrarRespuestaCompaniaService service) {
        this.service = service;
    }

    @PostMapping(path = "/registrarRespuestaCompania", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RegistrarRespuestaCompaniaResponseDto> ingresar(
            @Valid @RequestBody final RegistrarRespuestaCompaniaRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/registrarRespuestaCompania");
        }

        final RegistrarRespuestaCompaniaResponseDto resp = service.registrarRespuestaCompania(request);
        return ResponseEntity.ok(resp);
    }
	
}
