/*
 * =============================================================================
 * Banco de Chile — ms-pseg-cotizaciones-mantenedor
 * Controller    : ConsultarPlantillaMateriaAseguradaController
 * Endpoint      : POST /cotizaciones/consultarPlantillaMateriaAsegurada
 * Descripción   : Invoca el SP pcseSPConsultarPlantillaMateriaAsegurada.
 * Normas        :
 *   - Logging seguro (CWE-117): INFO sin datos sensibles; DEBUG con máscara.
 *   - Request body validado con @Valid.
 *   - Contrato JSON mantiene p_* según SP.
 * =============================================================================
 */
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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ConsultarPlantillaMateriaAseguradaService;

@RestController
@Validated
@RequestMapping(path = "/cotizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Cotizaciones - Plantilla Materia Asegurada", description = "Operaciones de mantenedor para plantillas de Materia Asegurada")
public class ConsultarPlantillaMateriaAseguradaController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultarPlantillaMateriaAseguradaController.class);

    private final ConsultarPlantillaMateriaAseguradaService service;

    public ConsultarPlantillaMateriaAseguradaController(final ConsultarPlantillaMateriaAseguradaService service) {
        this.service = service;
    }

    /**
     * Consulta la plantilla de Materia Asegurada por rubro y tipo de seguro.
     *
     * @param request cuerpo con p_id_rubro y p_id_tipo_seguro
     * @return respuesta normalizada con p_cursor, vcEstado, vcEstadoCreacion, código y mensaje
     */
    @Operation(
        summary = "Consultar plantilla de Materia Asegurada",
        description = "Invoca el procedimiento almacenado correspondiente y retorna la plantilla (campos y listas).",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ConsultarPlantillaMateriaAseguradaResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(path = "/consultarPlantillaMateriaAsegurada", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConsultarPlantillaMateriaAseguradaResponseDto> consultar(
            @Valid @RequestBody final ConsultarPlantillaMateriaAseguradaRequestDto request) {

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("POST /cotizaciones/consultarPlantillaMateriaAsegurada");
        }


        final ConsultarPlantillaMateriaAseguradaResponseDto resp = service.consultar(request);
        return ResponseEntity.ok(resp);
    }

 
}
