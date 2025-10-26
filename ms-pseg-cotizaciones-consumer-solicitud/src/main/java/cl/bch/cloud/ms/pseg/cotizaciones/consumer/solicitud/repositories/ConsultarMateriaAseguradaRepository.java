/*
 * ============================================================================
 * Proyecto   : ms-pseg-cotizaciones-mantenedor
 * Módulo     : Cotizaciones - Consultar Materia Asegurada
 * Autor      : ChatGPT (asistente)
 * Descripción: Clases del endpoint /consultarMateriaAsegurada
 * Normas/arquetipo:
 *   - Logging con SLF4J (sin exponer datos sensibles ni datos personales).
 *   - Manejo de excepciones controlado (sin filtrar stacktrace a la respuesta).
 *   - Validación con Bean Validation (jakarta.validation).
 *   - DTOs con @JsonProperty para respetar nombres exactos del SP.
 *   - Repository -> Service -> Controller (SoC / SOLID).
 *   - Sin dependencias a frameworks de logging distintos a SLF4J.
 *   - Compatible con Spring Boot 3.x (jakarta.*).
 * ============================================================================
 */

package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaResponseDto;

public interface ConsultarMateriaAseguradaRepository {
    ConsultarMateriaAseguradaResponseDto ejecutarSpConsultarMateriaAsegurada(ConsultarMateriaAseguradaRequestDto request);
}
