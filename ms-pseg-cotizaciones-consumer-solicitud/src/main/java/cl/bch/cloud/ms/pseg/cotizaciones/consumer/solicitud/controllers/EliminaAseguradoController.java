package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminaAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminaAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminaAseguradoService;

@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class EliminaAseguradoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminaAseguradoController.class);
    private final EliminaAseguradoService service;

    public EliminaAseguradoController(final EliminaAseguradoService service) {
        this.service = service;
    }

    @PostMapping(path = "/eliminarAsegurado", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EliminaAseguradoResponseDto> eliminar(@Valid @RequestBody final EliminaAseguradoRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/eliminarAsegurado  p_id_solicitud={} p_rut_asegurado='{}'",
                
                    request.getP_id_solicitud(),
                    mask(safe(request.getP_rut_asegurado())));
        }
        final EliminaAseguradoResponseDto resp = service.eliminar(request);
        return ResponseEntity.status(resp.getCodigo()).body(resp);
    }

    private static String safe(String v) { return v == null ? null : v.replace("\r","").replace("\n",""); }
    /** Solo afecta LOGs, no los parámetros enviados al SP */
    private static String mask(String v) { return v == null ? null : (v.length() <= 4 ? "***" : ("***" + v.substring(v.length()-4))); }
}
