package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarCompaniasTipoSeguroService;

/**
 * =============================================================================
 * Controller   : ListarCompaniasTipoSeguroController
 * Endpoint     : POST /cotizaciones/listarCompaniasTipoSeguro
 * Descripción  : Lista compañías de seguro por solicitud/rubro/tipo seguro.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarCompaniasTipoSeguroController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarCompaniasTipoSeguroController.class);

    private final ListarCompaniasTipoSeguroService service;

    public ListarCompaniasTipoSeguroController(final ListarCompaniasTipoSeguroService service) {
        this.service = service;
    }

    @PostMapping(path = "/listarCompaniasTipoSeguro", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ListarCompaniasTipoSeguroResponseDto> listar(
            @Valid @RequestBody final ListarCompaniasTipoSeguroRequestDto request)
            throws PlataformaBaseException, IllegalArgumentException {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/listarCompaniasTipoSeguro");
        }


        final ListarCompaniasTipoSeguroResponseDto resp = service.listar(request);
        return ResponseEntity.ok(resp);
    }


}
