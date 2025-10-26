package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de entrada 1:1 con pcseSPModificaBeneficiario.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModificarBeneficiarioRequestDto {

    @NotNull
    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @NotBlank
    @JsonProperty("p_rut_beneficiario")
    private String p_rut_beneficiario;

    // --- Datos Modificables ---
    @NotBlank @JsonProperty("p_nombre_razon_social_beneficiario")
    private String p_nombre_razon_social_beneficiario;

    @NotBlank @JsonProperty("p_mail_beneficiario")
    private String p_mail_beneficiario;

    @NotBlank @JsonProperty("p_telefono_beneficiario")
    private String p_telefono_beneficiario;

    @NotBlank @JsonProperty("p_region_beneficiario")
    private String p_region_beneficiario;

    @NotBlank @JsonProperty("p_ciudad_beneficiario")
    private String p_ciudad_beneficiario;

    @NotBlank @JsonProperty("p_comuna_beneficiario")
    private String p_comuna_beneficiario;

    @NotBlank @JsonProperty("p_direccion_beneficiario")
    private String p_direccion_beneficiario;

    @NotBlank @JsonProperty("p_numero_dir_beneficiario")
    private String p_numero_dir_beneficiario;

    @NotBlank @JsonProperty("p_departamento_block_beneficiario")
    private String p_departamento_block_beneficiario;

    @NotBlank @JsonProperty("p_casa_beneficiario")
    private String p_casa_beneficiario;

    @NotBlank
    @JsonProperty("p_usuario_modificacion")
    private String p_usuario_modificacion;

    // Getters/Setters
    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long v) { this.p_id_solicitud = v; }

    public String getP_rut_beneficiario() { return p_rut_beneficiario; }
    public void setP_rut_beneficiario(String v) { this.p_rut_beneficiario = v; }

    public String getP_nombre_razon_social_beneficiario() { return p_nombre_razon_social_beneficiario; }
    public void setP_nombre_razon_social_beneficiario(String v) { this.p_nombre_razon_social_beneficiario = v; }

    public String getP_mail_beneficiario() { return p_mail_beneficiario; }
    public void setP_mail_beneficiario(String v) { this.p_mail_beneficiario = v; }

    public String getP_telefono_beneficiario() { return p_telefono_beneficiario; }
    public void setP_telefono_beneficiario(String v) { this.p_telefono_beneficiario = v; }

    public String getP_region_beneficiario() { return p_region_beneficiario; }
    public void setP_region_beneficiario(String v) { this.p_region_beneficiario = v; }

    public String getP_ciudad_beneficiario() { return p_ciudad_beneficiario; }
    public void setP_ciudad_beneficiario(String v) { this.p_ciudad_beneficiario = v; }

    public String getP_comuna_beneficiario() { return p_comuna_beneficiario; }
    public void setP_comuna_beneficiario(String v) { this.p_comuna_beneficiario = v; }

    public String getP_direccion_beneficiario() { return p_direccion_beneficiario; }
    public void setP_direccion_beneficiario(String v) { this.p_direccion_beneficiario = v; }

    public String getP_numero_dir_beneficiario() { return p_numero_dir_beneficiario; }
    public void setP_numero_dir_beneficiario(String v) { this.p_numero_dir_beneficiario = v; }

    public String getP_departamento_block_beneficiario() { return p_departamento_block_beneficiario; }
    public void setP_departamento_block_beneficiario(String v) { this.p_departamento_block_beneficiario = v; }

    public String getP_casa_beneficiario() { return p_casa_beneficiario; }
    public void setP_casa_beneficiario(String v) { this.p_casa_beneficiario = v; }

    public String getP_usuario_modificacion() { return p_usuario_modificacion; }
    public void setP_usuario_modificacion(String v) { this.p_usuario_modificacion = v; }
}
