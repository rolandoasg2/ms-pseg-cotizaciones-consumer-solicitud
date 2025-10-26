/*
 * =============================================================================
 * Banco de Chile — ms-pseg-cotizaciones-mantenedor
 * Service       : ListarBancoService
 * Descripción   : Contrato de negocio para listar bancos vigentes.
 * Notas         : No recibe parámetros (alineado con el SP).
 * =============================================================================
 */
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBancoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Servicio para invocar el flujo de listado de bancos.
 */
public interface ListarBancoService {

    /**
     * Lista bancos vigentes.
     *
     * <p>No requiere parámetros de entrada (coincide con la firma del SP).</p>
     *
     * @return respuesta normalizada (código, mensaje, {@code p_cursor}, {@code vcEstado}, {@code vcEstadoCreacion})
     * @throws PlataformaBaseException error de integración o del SP
     * @throws IllegalArgumentException reservado para validaciones técnicas futuras
     */
    ListarBancoResponseDto listar() throws PlataformaBaseException, IllegalArgumentException;
}
