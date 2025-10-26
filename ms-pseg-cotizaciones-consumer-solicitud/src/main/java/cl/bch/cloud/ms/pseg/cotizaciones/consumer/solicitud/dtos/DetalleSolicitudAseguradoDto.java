package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/** Ítem del cursor c_asegurados. */
@JsonPropertyOrder({
        "rut_asegurado",
        "nombre_razon_social_asegurado",
        "mail_asegurado",
        "telefono_asegurado",
        "region_asegurado",
        "ciudad_asegurado",
        "comuna_asegurado",
        "direccion_asegurado",
        "numero_dir_asegurado",
        "departamento_block_asegurado",
        "casa_asegurado"
})
public class DetalleSolicitudAseguradoDto {

    @JsonProperty("rut_asegurado") private String rut_asegurado;
    @JsonProperty("nombre_razon_social_asegurado") private String nombre_razon_social_asegurado;
    @JsonProperty("mail_asegurado") private String mail_asegurado;
    @JsonProperty("telefono_asegurado") private String telefono_asegurado;
    @JsonProperty("region_asegurado") private String region_asegurado;
    @JsonProperty("ciudad_asegurado") private String ciudad_asegurado;
    @JsonProperty("comuna_asegurado") private String comuna_asegurado;
    @JsonProperty("direccion_asegurado") private String direccion_asegurado;
    @JsonProperty("numero_dir_asegurado") private String numero_dir_asegurado;
    @JsonProperty("departamento_block_asegurado") private String departamento_block_asegurado;
    @JsonProperty("casa_asegurado") private String casa_asegurado;

    public String getRut_asegurado() { return rut_asegurado; }
    public void setRut_asegurado(String v) { this.rut_asegurado = v; }
    public String getNombre_razon_social_asegurado() { return nombre_razon_social_asegurado; }
    public void setNombre_razon_social_asegurado(String v) { this.nombre_razon_social_asegurado = v; }
    public String getMail_asegurado() { return mail_asegurado; }
    public void setMail_asegurado(String v) { this.mail_asegurado = v; }
    public String getTelefono_asegurado() { return telefono_asegurado; }
    public void setTelefono_asegurado(String v) { this.telefono_asegurado = v; }
    public String getRegion_asegurado() { return region_asegurado; }
    public void setRegion_asegurado(String v) { this.region_asegurado = v; }
    public String getCiudad_asegurado() { return ciudad_asegurado; }
    public void setCiudad_asegurado(String v) { this.ciudad_asegurado = v; }
    public String getComuna_asegurado() { return comuna_asegurado; }
    public void setComuna_asegurado(String v) { this.comuna_asegurado = v; }
    public String getDireccion_asegurado() { return direccion_asegurado; }
    public void setDireccion_asegurado(String v) { this.direccion_asegurado = v; }
    public String getNumero_dir_asegurado() { return numero_dir_asegurado; }
    public void setNumero_dir_asegurado(String v) { this.numero_dir_asegurado = v; }
    public String getDepartamento_block_asegurado() { return departamento_block_asegurado; }
    public void setDepartamento_block_asegurado(String v) { this.departamento_block_asegurado = v; }
    public String getCasa_asegurado() { return casa_asegurado; }
    public void setCasa_asegurado(String v) { this.casa_asegurado = v; }
}
