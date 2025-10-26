// src/main/java/com/plataformasemi/cotizaciones/dto/ModificarAseguradoRequestDto.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "p_id_solicitud",
        "p_rut_asegurado",
        "p_nombre_razon_social_asegurado",
        "p_mail_asegurado",
        "p_telefono_asegurado",
        "p_region_asegurado",
        "p_ciudad_asegurado",
        "p_comuna_asegurado",
        "p_direccion_asegurado",
        "p_numero_dir_asegurado",
        "p_departamento_block_asegurado",
        "p_casa_asegurado",
        "p_usuario_modificacion"
})
public class ModificarAseguradoRequestDto {

    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @JsonProperty("p_rut_asegurado")
    private String p_rut_asegurado;

    @JsonProperty("p_nombre_razon_social_asegurado")
    private String p_nombre_razon_social_asegurado;

    @JsonProperty("p_mail_asegurado")
    private String p_mail_asegurado;

    @JsonProperty("p_telefono_asegurado")
    private String p_telefono_asegurado;

    @JsonProperty("p_region_asegurado")
    private String p_region_asegurado;

    @JsonProperty("p_ciudad_asegurado")
    private String p_ciudad_asegurado;

    @JsonProperty("p_comuna_asegurado")
    private String p_comuna_asegurado;

    @JsonProperty("p_direccion_asegurado")
    private String p_direccion_asegurado;

    @JsonProperty("p_numero_dir_asegurado")
    private String p_numero_dir_asegurado;

    @JsonProperty("p_departamento_block_asegurado")
    private String p_departamento_block_asegurado;

    @JsonProperty("p_casa_asegurado")
    private String p_casa_asegurado;

    @JsonProperty("p_usuario_modificacion")
    private String p_usuario_modificacion;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long v) { this.p_id_solicitud = v; }

    public String getP_rut_asegurado() { return p_rut_asegurado; }
    public void setP_rut_asegurado(String v) { this.p_rut_asegurado = v; }

    public String getP_nombre_razon_social_asegurado() { return p_nombre_razon_social_asegurado; }
    public void setP_nombre_razon_social_asegurado(String v) { this.p_nombre_razon_social_asegurado = v; }

    public String getP_mail_asegurado() { return p_mail_asegurado; }
    public void setP_mail_asegurado(String v) { this.p_mail_asegurado = v; }

    public String getP_telefono_asegurado() { return p_telefono_asegurado; }
    public void setP_telefono_asegurado(String v) { this.p_telefono_asegurado = v; }

    public String getP_region_asegurado() { return p_region_asegurado; }
    public void setP_region_asegurado(String v) { this.p_region_asegurado = v; }

    public String getP_ciudad_asegurado() { return p_ciudad_asegurado; }
    public void setP_ciudad_asegurado(String v) { this.p_ciudad_asegurado = v; }

    public String getP_comuna_asegurado() { return p_comuna_asegurado; }
    public void setP_comuna_asegurado(String v) { this.p_comuna_asegurado = v; }

    public String getP_direccion_asegurado() { return p_direccion_asegurado; }
    public void setP_direccion_asegurado(String v) { this.p_direccion_asegurado = v; }

    public String getP_numero_dir_asegurado() { return p_numero_dir_asegurado; }
    public void setP_numero_dir_asegurado(String v) { this.p_numero_dir_asegurado = v; }

    public String getP_departamento_block_asegurado() { return p_departamento_block_asegurado; }
    public void setP_departamento_block_asegurado(String v) { this.p_departamento_block_asegurado = v; }

    public String getP_casa_asegurado() { return p_casa_asegurado; }
    public void setP_casa_asegurado(String v) { this.p_casa_asegurado = v; }

    public String getP_usuario_modificacion() { return p_usuario_modificacion; }
    public void setP_usuario_modificacion(String v) { this.p_usuario_modificacion = v; }
}
