package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListaProductosService;

/**
 * =============================================================================
 * Controller   : ListaProductosController
 * Endpoint     : POST /cotizaciones/listarProductos
 * Descripción  : Lista productos (tipos de seguros) vigentes por rubro.
 * Normas BCH   :
 *   - INFO sin datos sensibles; DEBUG con máscara/sanitización si aplica.
 *   - No exponer identificadores de negocio completos en logs.
 *   - Documentación OpenAPI en endpoints públicos.
 * =============================================================================
 *
 * PMD FIX (resumen):
 *  - AvoidDuplicateLiterals: literales extraídos a constantes.
 *  - CommentDefaultAccessModifier: constantes con modificador de acceso explícito.
 *  - AtLeastOneConstructor: constructor público explícito.
 */
@RestController
@Validated
@Tag(name = "Productos", description = "Operaciones para listar productos (tipos de seguros)")
@RequestMapping(path = "/cotizaciones", produces = ListaProductosController.MEDIA_JSON)
public class ListaProductosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListaProductosController.class);

    // PMD FIX: AvoidDuplicateLiterals + CommentDefaultAccessModifier → hacerlas privadas
    private static final String MEDIA_JSON = MediaType.APPLICATION_JSON_VALUE;  // PMD FIX

    private final ListaProductosService service;

    /** Constructor para inyección de dependencias (PMD: AtLeastOneConstructor). */
    public ListaProductosController(final ListaProductosService service) {
        this.service = service;
    }

    @Operation(
        summary = "Listar productos",
        description = "Invoca el procedimiento almacenado correspondiente y retorna los productos vigentes por rubro.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MEDIA_JSON,
                    schema = @Schema(implementation = ListaProductosResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )

    @PostMapping(path = "/listarProductos", consumes = MEDIA_JSON)
    public ResponseEntity<ListaProductosResponseDto> listar(@Valid @RequestBody final ListaProductosRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("listarProductos - init");
        }
        final ListaProductosResponseDto resp = service.listar(request);    
        
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("listarProductos - end");
        }
        
        return ResponseEntity.ok(resp);
    }
}
