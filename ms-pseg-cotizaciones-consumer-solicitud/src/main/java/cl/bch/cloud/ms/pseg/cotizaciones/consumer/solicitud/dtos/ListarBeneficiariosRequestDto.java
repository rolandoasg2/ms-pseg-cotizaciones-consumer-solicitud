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

package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ListarBeneficiariosRequestDto {

    // IN (idéntico al SP)
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }
}
