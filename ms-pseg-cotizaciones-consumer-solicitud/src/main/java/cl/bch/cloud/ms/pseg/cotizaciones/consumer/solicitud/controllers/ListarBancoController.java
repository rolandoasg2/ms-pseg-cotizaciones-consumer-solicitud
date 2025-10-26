/*
 * =============================================================================
 * Banco de Chile — ms-pseg-cotizaciones-mantenedor
 * Controller    : ListarBancoController
 * Endpoint      : GET /cotizaciones/listarBanco
 * Descripción   : Invoca el SP pcseSPListaBancos y retorna la lista de bancos.
 * Normas        :
 *   - Logging seguro (CWE-117): INFO sin datos sensibles.
 *   - No hay parámetros de entrada (coincide con el SP).
 *   - Documentación OpenAPI en endpoints públicos.
 * =============================================================================
 */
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBancoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarBancoService;

@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Cotizaciones - Bancos", description = "Operaciones del mantenedor relacionadas a bancos")
public class ListarBancoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarBancoController.class);

    private final ListarBancoService service;

    public ListarBancoController(final ListarBancoService service) {
        this.service = service;
    }

    /**
     * Lista bancos vigentes.
     *
     * @return respuesta normalizada con código, mensaje y lista de bancos
     */
    @Operation(
        summary = "Listar bancos",
        description = "Invoca al SP pcseSPListaBancos y retorna la lista de bancos.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ListarBancoResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @GetMapping(path = "/listarBanco")
    public ResponseEntity<ListarBancoResponseDto> listar() {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/listarBanco");
        }
        final ListarBancoResponseDto resp = service.listar();
        return ResponseEntity.ok(resp);
    }
}
