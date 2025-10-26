package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Item del cursor de pcseSPListarMedioPago
 * Orden según SELECT del SP:
 *   0) id_medio_de_pago (NUMBER)
 *   1) nombre_medio_de_pago (VARCHAR2)
 *   2) fecha_creacion (TO_CHAR 'YYYY-MM-DD') -> String
 *   3) usuario_creacion (VARCHAR2)
 *   4) fecha_modificacion (TO_CHAR 'YYYY-MM-DD') -> String
 *   5) usuario_modificacion (VARCHAR2)
 */
@JsonInclude(JsonInclude.Include.ALWAYS)
@JsonPropertyOrder({
        "id_medio_de_pago",
        "nombre_medio_de_pago",
        "fecha_creacion",
        "usuario_creacion",
        "fecha_modificacion",
        "usuario_modificacion"
})
public class ListarMedioPagoItemDto {

    private Long id_medio_de_pago;
    private String nombre_medio_de_pago;
    private String fecha_creacion;
    private String usuario_creacion;
    private String fecha_modificacion;
    private String usuario_modificacion;

    public Long getId_medio_de_pago() { return id_medio_de_pago; }
    public void setId_medio_de_pago(Long id_medio_de_pago) { this.id_medio_de_pago = id_medio_de_pago; }

    public String getNombre_medio_de_pago() { return nombre_medio_de_pago; }
    public void setNombre_medio_de_pago(String nombre_medio_de_pago) { this.nombre_medio_de_pago = nombre_medio_de_pago; }

    public String getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(String fecha_creacion) { this.fecha_creacion = fecha_creacion; }

    public String getUsuario_creacion() { return usuario_creacion; }
    public void setUsuario_creacion(String usuario_creacion) { this.usuario_creacion = usuario_creacion; }

    public String getFecha_modificacion() { return fecha_modificacion; }
    public void setFecha_modificacion(String fecha_modificacion) { this.fecha_modificacion = fecha_modificacion; }

    public String getUsuario_modificacion() { return usuario_modificacion; }
    public void setUsuario_modificacion(String usuario_modificacion) { this.usuario_modificacion = usuario_modificacion; }
}
