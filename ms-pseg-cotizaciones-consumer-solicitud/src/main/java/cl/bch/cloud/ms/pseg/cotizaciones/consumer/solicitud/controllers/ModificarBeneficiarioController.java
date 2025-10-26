package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarBeneficiarioService;

/*
 * ============================================================================
 * Controller: ModificarBeneficiarioController
 * Ruta oficial (norma Banco):
 *   - POST /cotizaciones/modificarBeneficiario
 * ============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ModificarBeneficiarioController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarBeneficiarioController.class);
    private final ModificarBeneficiarioService service;

    public ModificarBeneficiarioController(ModificarBeneficiarioService service) {
        this.service = service;
    }

    @PostMapping(path = "/modificarBeneficiario", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ModificarBeneficiarioResponseDto> modificar(@Valid @RequestBody ModificarBeneficiarioRequestDto req) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Solicitan modificacion de beneficiario");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("modificarBeneficiario p_id_solicitud={} p_rut_beneficiario={} p_usuario_modificacion={}",
                    maskId(req.getP_id_solicitud()), maskRut(req.getP_rut_beneficiario()), maskText(req.getP_usuario_modificacion()));
        }

        ModificarBeneficiarioResponseDto resp = service.modificar(req);
        HttpStatus http = resp.getCodigo() > 0 ? HttpStatus.valueOf(resp.getCodigo()) : HttpStatus.OK;
        return new ResponseEntity<>(resp, http);
    }

    private String maskId(Number n) {
        if (n == null) return "null";
        String s = String.valueOf(n.longValue());
        if (s.length() <= 2) return "**";
        return s.substring(0, 1) + "**" + s.substring(s.length() - 1);
    }
    private String maskRut(String rut) {
        if (rut == null || rut.isEmpty()) return "null";
        String s = rut.trim();
        if (s.length() <= 3) return "***";
        return s.substring(0, 2) + "***" + s.substring(s.length() - 1);
    }
    private String maskText(String v) {
        if (v == null || v.isEmpty()) return "null";
        return (v.length() <= 3) ? "***" : (v.substring(0, 1) + "***");
    }
}
