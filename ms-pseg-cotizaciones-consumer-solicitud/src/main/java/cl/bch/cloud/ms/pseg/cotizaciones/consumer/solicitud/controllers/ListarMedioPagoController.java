package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarMedioPagoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarMedioPagoService;

/**
 * =============================================================================
 * Controller   : ListarMedioPagoController
 * Endpoint     : GET /cotizaciones/listarMedioPago
 * Descripción  : Lista medios de pago desde pcseSPListarMedioPago.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - HTTP 200 siempre; código de negocio en el body.
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarMedioPagoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarMedioPagoController.class);

    private final ListarMedioPagoService service;

    public ListarMedioPagoController(final ListarMedioPagoService service) {
        this.service = service;
    }

    @GetMapping(path = "/listarMedioPago")
    public ResponseEntity<ListarMedioPagoResponseDto> listar() throws PlataformaBaseException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarMedioPago");
        }

        final ListarMedioPagoResponseDto resp = service.listar();
        return ResponseEntity.ok(resp);
    }
}
