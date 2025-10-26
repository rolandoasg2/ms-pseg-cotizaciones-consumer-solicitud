/*
 * =============================================================================
 * Banco de Chile — ms-pseg-cotizaciones-mantenedor
 * Módulo       : ListarBeneficiarios
 * Descripción  : Invoca SP pcseSPListarBeneficiarios para listar beneficiarios
 *                de una solicitud. Nombres/tipos 1:1 con el SP.
 * Notas        :
 *   - 200 si vcEstado == 'OK'
 *   - 400 (mensaje = vcEstadoCreacion) si vcEstado != 'OK' (error funcional)
 *   - 500 solo para error técnico (excepción)
 *   - Fechas del cursor se formatean "yyyy-MM-dd HH:mm:ss"
 *   - Logs prudentes (sin datos sensibles)
 * =============================================================================
 */

package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarBeneficiariosService;

@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarBeneficiariosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarBeneficiariosController.class);
    private final ListarBeneficiariosService service;

    public ListarBeneficiariosController(final ListarBeneficiariosService service) {
        this.service = service;
    }

    @PostMapping(path = "/listarBeneficiarios", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarBeneficiariosResponseDto> listar(@RequestBody final ListarBeneficiariosRequestDto request) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarBeneficiarios");
        }
        final ListarBeneficiariosResponseDto resp = service.listar(request);
        return ResponseEntity.ok(resp);
    }
}
