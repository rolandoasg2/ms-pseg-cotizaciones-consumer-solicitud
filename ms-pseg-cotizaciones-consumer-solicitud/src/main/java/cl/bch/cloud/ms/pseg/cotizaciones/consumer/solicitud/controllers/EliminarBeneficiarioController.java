package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminarBeneficiarioService;

/*
 * ============================================================================
 * Controller: EliminarBeneficiarioController
 * Ruta oficial (norma Banco):
 *   - POST /cotizaciones/eliminarBeneficiario
 *
 * Normas/arquetipo:
 * - Logging con SLF4J (sin exponer datos sensibles).
 * - Manejo de errores genérico con códigos HTTP consistentes.
 * - Campos de respuesta estándar: codigo, mensaje, estado, estado_creacion.
 * - Validación de entrada con Bean Validation (jakarta.validation).
 * ============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class EliminarBeneficiarioController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarBeneficiarioController.class);
    private final EliminarBeneficiarioService service;

    public EliminarBeneficiarioController(EliminarBeneficiarioService service) {
        this.service = service;
    }

    @PostMapping(path = "/eliminarBeneficiario", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EliminarBeneficiarioResponseDto> eliminar(@Valid @RequestBody EliminarBeneficiarioRequestDto req) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Solicitan eliminacion de beneficiario");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("eliminarBeneficiario p_id_solicitud={} p_rut_beneficiario={}",
                    maskId(req.getP_id_solicitud()), maskRut(req.getP_rut_beneficiario()));
        }

        EliminarBeneficiarioResponseDto resp = service.eliminar(req);
        HttpStatus http = resp.getCodigo() > 0 ? HttpStatus.valueOf(resp.getCodigo()) : HttpStatus.OK;
        return new ResponseEntity<>(resp, http);
    }

    // Utilidades simples para no exponer datos sensibles completos en logs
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
}
