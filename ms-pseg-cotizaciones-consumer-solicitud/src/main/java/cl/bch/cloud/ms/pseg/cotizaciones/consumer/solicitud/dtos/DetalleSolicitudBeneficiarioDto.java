package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/** Ítem del cursor c_beneficiarios. */
@JsonPropertyOrder({
        "rut_beneficiario",
        "nombre_razon_social_beneficiario",
        "mail_beneficiario",
        "telefono_beneficiario",
        "region_beneficiario",
        "ciudad_beneficiario",
        "comuna_beneficiario",
        "direccion_beneficiario",
        "numero_dir_beneficiario",
        "departamento_block_beneficiario",
        "casa_beneficiario"
})
public class DetalleSolicitudBeneficiarioDto {

    @JsonProperty("rut_beneficiario") private String rut_beneficiario;
    @JsonProperty("nombre_razon_social_beneficiario") private String nombre_razon_social_beneficiario;
    @JsonProperty("mail_beneficiario") private String mail_beneficiario;
    @JsonProperty("telefono_beneficiario") private String telefono_beneficiario;
    @JsonProperty("region_beneficiario") private String region_beneficiario;
    @JsonProperty("ciudad_beneficiario") private String ciudad_beneficiario;
    @JsonProperty("comuna_beneficiario") private String comuna_beneficiario;
    @JsonProperty("direccion_beneficiario") private String direccion_beneficiario;
    @JsonProperty("numero_dir_beneficiario") private String numero_dir_beneficiario;
    @JsonProperty("departamento_block_beneficiario") private String departamento_block_beneficiario;
    @JsonProperty("casa_beneficiario") private String casa_beneficiario;

    public String getRut_beneficiario() { return rut_beneficiario; }
    public void setRut_beneficiario(String v) { this.rut_beneficiario = v; }
    public String getNombre_razon_social_beneficiario() { return nombre_razon_social_beneficiario; }
    public void setNombre_razon_social_beneficiario(String v) { this.nombre_razon_social_beneficiario = v; }
    public String getMail_beneficiario() { return mail_beneficiario; }
    public void setMail_beneficiario(String v) { this.mail_beneficiario = v; }
    public String getTelefono_beneficiario() { return telefono_beneficiario; }
    public void setTelefono_beneficiario(String v) { this.telefono_beneficiario = v; }
    public String getRegion_beneficiario() { return region_beneficiario; }
    public void setRegion_beneficiario(String v) { this.region_beneficiario = v; }
    public String getCiudad_beneficiario() { return ciudad_beneficiario; }
    public void setCiudad_beneficiario(String v) { this.ciudad_beneficiario = v; }
    public String getComuna_beneficiario() { return comuna_beneficiario; }
    public void setComuna_beneficiario(String v) { this.comuna_beneficiario = v; }
    public String getDireccion_beneficiario() { return direccion_beneficiario; }
    public void setDireccion_beneficiario(String v) { this.direccion_beneficiario = v; }
    public String getNumero_dir_beneficiario() { return numero_dir_beneficiario; }
    public void setNumero_dir_beneficiario(String v) { this.numero_dir_beneficiario = v; }
    public String getDepartamento_block_beneficiario() { return departamento_block_beneficiario; }
    public void setDepartamento_block_beneficiario(String v) { this.departamento_block_beneficiario = v; }
    public String getCasa_beneficiario() { return casa_beneficiario; }
    public void setCasa_beneficiario(String v) { this.casa_beneficiario = v; }
}
