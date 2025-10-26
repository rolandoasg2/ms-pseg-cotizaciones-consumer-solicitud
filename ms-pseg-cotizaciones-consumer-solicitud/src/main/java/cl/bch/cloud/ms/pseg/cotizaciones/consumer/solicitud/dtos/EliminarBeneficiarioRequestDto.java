package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de entrada para pcseSPEliminaBeneficiario.
 * Mantiene nombres 1:1 con el SP.
 *
 * pcseSPEliminaBeneficiario(
 *   p_id_solicitud      IN NUMBER,
 *   p_rut_beneficiario  IN VARCHAR2,
 *   vcEstado            OUT VARCHAR2,
 *   vcEstadoCreacion    OUT VARCHAR2
 * )
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EliminarBeneficiarioRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotBlank
    @JsonProperty("p_rut_beneficiario")
    private String p_rut_beneficiario;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public String getP_rut_beneficiario() { return p_rut_beneficiario; }
    public void setP_rut_beneficiario(String p_rut_beneficiario) { this.p_rut_beneficiario = p_rut_beneficiario; }
}
