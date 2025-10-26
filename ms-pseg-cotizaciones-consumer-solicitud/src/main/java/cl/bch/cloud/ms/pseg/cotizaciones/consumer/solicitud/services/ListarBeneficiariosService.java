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

package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosResponseDto;

public interface ListarBeneficiariosService {
    ListarBeneficiariosResponseDto listar(ListarBeneficiariosRequestDto req) throws IllegalArgumentException;
}
