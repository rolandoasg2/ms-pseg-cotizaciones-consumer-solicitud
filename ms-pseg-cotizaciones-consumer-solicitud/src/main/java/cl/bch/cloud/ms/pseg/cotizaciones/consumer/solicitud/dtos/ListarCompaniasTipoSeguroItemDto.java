package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.OffsetDateTime;

/**
 * Item del cursor de pcseSPListarCompaniasTipoSeguro.
 * Nombres EXACTOS en minúsculas (snake_case) según lo solicitado.
 *
 * Orden esperado por índice en el REF CURSOR:
 *  0) id_compania_seguro (NUMBER)
 *  1) rut_compania_seguro (VARCHAR2)
 *  2) nombre_compania_seguro (VARCHAR2)
 *  3) direccion_compania_seguro (VARCHAR2)
 *  4) telefono_compania_seguro (VARCHAR2)
 *  5) correo_compania_seguro (VARCHAR2)
 *  6) id_ejecutivo_cia (NUMBER)
 *  7) nombre_ejecutivo_cia (VARCHAR2)
 *  8) correo_ejecutivo_cia (VARCHAR2)
 *  9) fecha_creacion (DATE/TIMESTAMP)
 * 10) usuario_creacion (VARCHAR2)
 * 11) fecha_modificacion (DATE/TIMESTAMP)
 * 12) usuario_modificacion (VARCHAR2)
 */

@JsonPropertyOrder({
        "id_compania_seguro",
        "rut_compania_seguro",
        "nombre_compania_seguro",
        "direccion_compania_seguro",
        "telefono_compania_seguro",
        "correo_compania_seguro",
        "id_ejecutivo_cia",
        "nombre_ejecutivo_cia",
        "correo_ejecutivo_cia",
        "fecha_creacion",
        "usuario_creacion",
        "fecha_modificacion",
        "usuario_modificacion"
})
public class ListarCompaniasTipoSeguroItemDto {

    @JsonProperty("id_compania_seguro")
    private Long id_compania_seguro;

    @JsonProperty("rut_compania_seguro")
    private String rut_compania_seguro;

    @JsonProperty("nombre_compania_seguro")
    private String nombre_compania_seguro;

    @JsonProperty("direccion_compania_seguro")
    private String direccion_compania_seguro;

    @JsonProperty("telefono_compania_seguro")
    private String telefono_compania_seguro;

    @JsonProperty("correo_compania_seguro")
    private String correo_compania_seguro;

    @JsonProperty("id_ejecutivo_cia")
    private Long id_ejecutivo_cia;

    @JsonProperty("nombre_ejecutivo_cia")
    private String nombre_ejecutivo_cia;

    @JsonProperty("correo_ejecutivo_cia")
    private String correo_ejecutivo_cia;

    @JsonProperty("fecha_creacion")
    private OffsetDateTime fecha_creacion;

    @JsonProperty("usuario_creacion")
    private String usuario_creacion;

    @JsonProperty("fecha_modificacion")
    private OffsetDateTime fecha_modificacion;

    @JsonProperty("usuario_modificacion")
    private String usuario_modificacion;

    // Getters/Setters con los mismos nombres (snake_case)
    public Long getId_compania_seguro() { return id_compania_seguro; }
    public void setId_compania_seguro(Long id_compania_seguro) { this.id_compania_seguro = id_compania_seguro; }

    public String getRut_compania_seguro() { return rut_compania_seguro; }
    public void setRut_compania_seguro(String rut_compania_seguro) { this.rut_compania_seguro = rut_compania_seguro; }

    public String getNombre_compania_seguro() { return nombre_compania_seguro; }
    public void setNombre_compania_seguro(String nombre_compania_seguro) { this.nombre_compania_seguro = nombre_compania_seguro; }

    public String getDireccion_compania_seguro() { return direccion_compania_seguro; }
    public void setDireccion_compania_seguro(String direccion_compania_seguro) { this.direccion_compania_seguro = direccion_compania_seguro; }

    public String getTelefono_compania_seguro() { return telefono_compania_seguro; }
    public void setTelefono_compania_seguro(String telefono_compania_seguro) { this.telefono_compania_seguro = telefono_compania_seguro; }

    public String getCorreo_compania_seguro() { return correo_compania_seguro; }
    public void setCorreo_compania_seguro(String correo_compania_seguro) { this.correo_compania_seguro = correo_compania_seguro; }

    public Long getId_ejecutivo_cia() { return id_ejecutivo_cia; }
    public void setId_ejecutivo_cia(Long id_ejecutivo_cia) { this.id_ejecutivo_cia = id_ejecutivo_cia; }

    public String getNombre_ejecutivo_cia() { return nombre_ejecutivo_cia; }
    public void setNombre_ejecutivo_cia(String nombre_ejecutivo_cia) { this.nombre_ejecutivo_cia = nombre_ejecutivo_cia; }

    public String getCorreo_ejecutivo_cia() { return correo_ejecutivo_cia; }
    public void setCorreo_ejecutivo_cia(String correo_ejecutivo_cia) { this.correo_ejecutivo_cia = correo_ejecutivo_cia; }

    public OffsetDateTime getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(OffsetDateTime fecha_creacion) { this.fecha_creacion = fecha_creacion; }

    public String getUsuario_creacion() { return usuario_creacion; }
    public void setUsuario_creacion(String usuario_creacion) { this.usuario_creacion = usuario_creacion; }

    public OffsetDateTime getFecha_modificacion() { return fecha_modificacion; }
    public void setFecha_modificacion(OffsetDateTime fecha_modificacion) { this.fecha_modificacion = fecha_modificacion; }

    public String getUsuario_modificacion() { return usuario_modificacion; }
    public void setUsuario_modificacion(String usuario_modificacion) { this.usuario_modificacion = usuario_modificacion; }
}
