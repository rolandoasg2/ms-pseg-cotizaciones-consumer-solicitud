package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarPadreService;


/**
 * =============================================================================
 * Controller   : ListarPadreController
 * Endpoint     : GET /cotizaciones/listarPadre
 * Descripción  : Lista los nombres de listas padre desde PCSETListaPadre.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización.
 *   - Errores de negocio: SIEMPRE HTTP 200 (código en el body).
 * =============================================================================
 */

@RestController
@Validated
@Tag(name = "Estados", description = "Operaciones para listar estados de solicitud")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)

public class ListarPadreController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarPadreController.class);

    private final ListarPadreService service;

    public ListarPadreController(final ListarPadreService service) {
        this.service = service;
        
    }
    
    @Operation(
    	    summary = "Listar registros padre",
    	    description = "Invoca el procedimiento almacenado correspondiente y retorna los registros padre vigentes.",
    	    responses = {
    	        @ApiResponse(responseCode = "200", description = "Operación exitosa",
    	            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
    	                schema = @Schema(implementation = ListarPadreResponseDto.class))),
    	        @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
    	        @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
    	    }
    	)
    
    @GetMapping(path = "/listarPadre")
    public ResponseEntity<ListarPadreResponseDto> listar() {
    	
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarPadre");
        }

        final ListarPadreResponseDto resp = service.listar();

        if (LOGGER.isDebugEnabled() && resp != null) {
            int count = (resp.getP_cursor() == null) ? 0 : resp.getP_cursor().size();
            LOGGER.debug("listarPadre resultado vcEstado={}, items={}", resp.getVcEstado(), count);
        }

        
        // HTTP 200; código de negocio en el body
        return ResponseEntity.ok(resp); 
    }
}
