package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarTipoCuentaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarTipoCuentaService;

/**
 * =============================================================================
 * Controller   : ListarTipoCuentaController
 * Endpoint     : GET /cotizaciones/listarTipoCuenta
 * Descripción  : Lista tipos de cuenta desde pcseSPListarTipoCuenta.
 * Normas BCH   :
 *   - INFO sin datos sensibles.
 *   - HTTP 200 siempre; código de negocio en el body (codigo/mensaje).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarTipoCuentaController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarTipoCuentaController.class);

    private final ListarTipoCuentaService service;

    public ListarTipoCuentaController(final ListarTipoCuentaService service) {
        this.service = service;
    }

    @GetMapping("/listarTipoCuenta")
    public ResponseEntity<ListarTipoCuentaResponseDto> listar() throws PlataformaBaseException {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarTipoCuenta");
        }
        final ListarTipoCuentaResponseDto resp = service.listar();
        return ResponseEntity.ok(resp);
    }
}
