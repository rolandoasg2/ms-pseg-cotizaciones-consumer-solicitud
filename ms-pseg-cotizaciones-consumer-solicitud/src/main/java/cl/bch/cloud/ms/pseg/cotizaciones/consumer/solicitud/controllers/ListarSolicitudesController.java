package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarSolicitudesResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarSolicitudesService;

/**
 * Controller: ListarSolicitudesController
 * BCH normas: logs en INFO sin datos sensibles; DEBUG con máscara/sanitización.
 * Endpoint POST (con body JSON) — p_id_usuario, p_fecha (dd/MM/yyyy), p_tipo_usuario.
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarSolicitudesController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarSolicitudesController.class);

    private final ListarSolicitudesService service;

    public ListarSolicitudesController(final ListarSolicitudesService service) {
        this.service = service;
    }

    @PostMapping(path = "/listarSolicitudes", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarSolicitudesResponseDto> listar(
            @Valid @RequestBody final ListarSolicitudesRequestDto request) {

        // INFO sin datos de negocio
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarSolicitudes");
        }


        final ListarSolicitudesResponseDto resp = service.listar(request);
        return ResponseEntity.status(resp.getCodigo()).body(resp);
    }


}
