// src/main/java/com/plataformasemi/cotizaciones/controller/ModificarAseguradoController.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarAseguradoService;

@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ModificarAseguradoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarAseguradoController.class);
    private final ModificarAseguradoService service;

    public ModificarAseguradoController(final ModificarAseguradoService service) {
        this.service = service;
    }

    @PostMapping(path = "/modificarAsegurado", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ModificarAseguradoResponseDto> modificar(@Valid @RequestBody final ModificarAseguradoRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/modificarAsegurado p_id_solicitud={} p_rut_asegurado='{}' p_usuario_modificacion='{}'",
                    maskId(request.getP_id_solicitud()),
                    mask(safe(request.getP_rut_asegurado())),
                    mask(safe(request.getP_usuario_modificacion())));
        }
        final ModificarAseguradoResponseDto resp = service.modificar(request);
        return ResponseEntity.status(resp.getCodigo()).body(resp);
    }

    private static String safe(String v) { return v == null ? null : v.replace("\r","").replace("\n",""); }
    /** Solo afecta LOGs, no los parámetros enviados al SP */
    private static String mask(String v) { return v == null ? null : (v.length() <= 4 ? "***" : ("***" + v.substring(v.length()-4))); }
    private static String maskId(Long id) {
        if (id == null) return null;
        var s = id.toString();
        return s.length() <= 3 ? "***" : ("***" + s.substring(s.length()-3));
    }
}
