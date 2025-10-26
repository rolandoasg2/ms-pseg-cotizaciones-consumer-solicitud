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

/**
 * Item devuelto por el cursor del SP (orden y nombres según SELECT).
 */
public class ListarBeneficiariosItemDto {

    private String rut_beneficiario;
    private String nombre_razon_social_beneficiario;
    private String mail_beneficiario;
    private String telefono_beneficiario;
    private String region_beneficiario;
    private String ciudad_beneficiario;
    private String comuna_beneficiario;
    private String direccion_beneficiario;
    private String numero_dir_beneficiario;
    private String departamento_block_beneficiario;
    private String casa_beneficiario;
    private String fecha_creacion;      // formateada a texto
    private String usuario_creacion;
    private String fecha_modificacion;  // formateada a texto
    private String usuario_modificacion;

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

    public String getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(String v) { this.fecha_creacion = v; }

    public String getUsuario_creacion() { return usuario_creacion; }
    public void setUsuario_creacion(String v) { this.usuario_creacion = v; }

    public String getFecha_modificacion() { return fecha_modificacion; }
    public void setFecha_modificacion(String v) { this.fecha_modificacion = v; }

    public String getUsuario_modificacion() { return usuario_modificacion; }
    public void setUsuario_modificacion(String v) { this.usuario_modificacion = v; }
}
