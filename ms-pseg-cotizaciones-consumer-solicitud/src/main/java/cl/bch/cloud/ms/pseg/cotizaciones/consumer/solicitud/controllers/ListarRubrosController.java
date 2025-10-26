/*
 * =============================================================================
 * Banco de Chile — ms-pseg-cotizaciones-mantenedor
 * Controller    : ListarRubrosController
 * Endpoint      : GET /cotizaciones/listarRubros
 * Descripción   : Invoca el SP pcseSPListaRubros y retorna la lista de rubros.
 * Normas BCH    :
 *   - INFO sin datos sensibles; DEBUG con conteo/código si aplica.
 *   - Sin parámetros de entrada (coincide con el SP).
 *   - HTTP 200 OK siempre; el estado de negocio va en el body (codigo/mensaje).
 * =============================================================================
 */
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.validation.Valid; // (no se usa ahora, pero coherencia con el estándar)
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarRubrosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarRubrosService;

@RestController
@Validated
@Tag(name = "Rubros", description = "Operaciones para listar rubros")
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListarRubrosController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarRubrosController.class);

    private final ListarRubrosService service;

    public ListarRubrosController(final ListarRubrosService service) {
        this.service = service;
    }

    /**
     * Lista rubros vigentes.
     *
     * @return {@link ListarRubrosResponseDto} con codigo, mensaje y lista de rubros
     */
    @Operation(
        summary = "Listar rubros",
        description = "Invoca el procedimiento almacenado correspondiente y retorna la lista de rubros vigentes.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ListarRubrosResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @GetMapping(path = "/listarRubros")
    public ResponseEntity<ListarRubrosResponseDto> listar() {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarRubros");
        }

        final ListarRubrosResponseDto resp = service.listar();
        return ResponseEntity.ok(resp);
    }
}
