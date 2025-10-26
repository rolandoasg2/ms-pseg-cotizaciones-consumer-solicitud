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
import org.springframework.web.bind.annotation.*;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminarCompaniasSolicitudService;

/**
 * Controlador REST para el endpoint de eliminar compañías asociadas a una solicitud.
 *
 * <p>Normas aplicadas:
 * <ul>
 *   <li>Comentarios de clase y métodos públicos (documentación).</li>
 *   <li>Inyección por constructor con campos {@code final}.</li>
 *   <li>Uso de braces en if (PMD: ControlStatementBraces).</li>
 *   <li>Logs no verbosos y sin datos sensibles (norma banco).</li>
 *   <li>Sin cambios de lógica: se delega al servicio y se retorna el mismo DTO.</li>
 * </ul>
 * </p>
 *
 * @author Equipo
 * @since 2025-10
 */
@RestController
@RequestMapping(path = "/cotizaciones")
@Tag(name = "Cotizaciones - Compañías")
public class EliminarCompaniasSolicitudController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(EliminarCompaniasSolicitudController.class);

    private final EliminarCompaniasSolicitudService service;

    /**
     * Crea el controlador con su dependencia requerida.
     *
     * @param service servicio de negocio para eliminar compañías de la solicitud
     */
    public EliminarCompaniasSolicitudController(final EliminarCompaniasSolicitudService service) {
        this.service = service;
    }

    /**
     * Elimina compañías previamente asociadas a una solicitud.
     *
     * <p><b>Seguridad:</b> No se registran datos sensibles del request en logs.</p>
     *
     * @param request payload de entrada (validado)
     * @return respuesta del proceso
     * @throws PlataformaBaseException si el servicio reporta un error de negocio/técnico
     */
    @Operation(
        summary = "Eliminar compañías de una solicitud",
        description = "Elimina compañías asociadas a una solicitud.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = EliminarCompaniasSolicitudResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida",
                content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno", content = @Content)
        }
    )
    @PostMapping(
        path = "/eliminarCompaniasSolicitud",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<EliminarCompaniasSolicitudResponseDto> eliminarCompaniasSolicitud(
            @Valid @RequestBody final EliminarCompaniasSolicitudRequestDto request)
            throws PlataformaBaseException {

        if (LOGGER.isInfoEnabled()) {
            // Evitamos loggear campos específicos del request para no depender de nombres de getters ni exponer datos.
            LOGGER.info("POST /cotizaciones/eliminarCompaniasSolicitud");
        }

        final EliminarCompaniasSolicitudResponseDto resp = service.eliminar(request);
        return ResponseEntity.ok(resp);
    }
}
