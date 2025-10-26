package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * DTO de fila del cursor de pcseSPConsultarMateriaAsegurada.
 * Tipos alineados a DDL:
 *  - NUMBER           -> BigDecimal
 *  - VARCHAR2         -> String
 *  - DATE/TIMESTAMP   -> java.sql.Timestamp
 */
public class ConsultarMateriaAseguradaItemDto {

    @JsonProperty("p_id_seccion")
    private BigDecimal p_id_seccion;

    @JsonProperty("p_descripcion_seccion")
    private String p_descripcion_seccion;

    @JsonProperty("p_id_linea")
    private BigDecimal p_id_linea;

    @JsonProperty("p_id_posicion")
    private BigDecimal p_id_posicion;

    @JsonProperty("p_tipo_dato")
    private String p_tipo_dato;

    @JsonProperty("p_valor_dato")
    private String p_valor_dato;

    @JsonProperty("p_largo_dato")
    private BigDecimal p_largo_dato;

    @JsonProperty("p_decimales_dato")
    private BigDecimal p_decimales_dato;

    // VARCHAR2(20)
    @JsonProperty("p_id_listapadre")
    private String p_id_listapadre;

    @JsonProperty("p_descripcion_listapadre")
    private String p_descripcion_listapadre;

    // VARCHAR2(20)
    @JsonProperty("p_id_listahijo")
    private String p_id_listahijo;

    @JsonProperty("p_descripcion_listahijo")
    private String p_descripcion_listahijo;

    @JsonProperty("p_fecha_creacion")
    private Timestamp p_fecha_creacion;

    // NUEVO en el cursor
    @JsonProperty("p_usuario_creacion")
    private String p_usuario_creacion;

    @JsonProperty("p_fecha_modificacion")
    private Timestamp p_fecha_modificacion;

    @JsonProperty("p_usuario_modificacion")
    private String p_usuario_modificacion;

    public BigDecimal getP_id_seccion() { return p_id_seccion; }
    public void setP_id_seccion(BigDecimal p_id_seccion) { this.p_id_seccion = p_id_seccion; }

    public String getP_descripcion_seccion() { return p_descripcion_seccion; }
    public void setP_descripcion_seccion(String p_descripcion_seccion) { this.p_descripcion_seccion = p_descripcion_seccion; }

    public BigDecimal getP_id_linea() { return p_id_linea; }
    public void setP_id_linea(BigDecimal p_id_linea) { this.p_id_linea = p_id_linea; }

    public BigDecimal getP_id_posicion() { return p_id_posicion; }
    public void setP_id_posicion(BigDecimal p_id_posicion) { this.p_id_posicion = p_id_posicion; }

    public String getP_tipo_dato() { return p_tipo_dato; }
    public void setP_tipo_dato(String p_tipo_dato) { this.p_tipo_dato = p_tipo_dato; }

    public String getP_valor_dato() { return p_valor_dato; }
    public void setP_valor_dato(String p_valor_dato) { this.p_valor_dato = p_valor_dato; }

    public BigDecimal getP_largo_dato() { return p_largo_dato; }
    public void setP_largo_dato(BigDecimal p_largo_dato) { this.p_largo_dato = p_largo_dato; }

    public BigDecimal getP_decimales_dato() { return p_decimales_dato; }
    public void setP_decimales_dato(BigDecimal p_decimales_dato) { this.p_decimales_dato = p_decimales_dato; }

    public String getP_id_listapadre() { return p_id_listapadre; }
    public void setP_id_listapadre(String p_id_listapadre) { this.p_id_listapadre = p_id_listapadre; }

    public String getP_descripcion_listapadre() { return p_descripcion_listapadre; }
    public void setP_descripcion_listapadre(String p_descripcion_listapadre) { this.p_descripcion_listapadre = p_descripcion_listapadre; }

    public String getP_id_listahijo() { return p_id_listahijo; }
    public void setP_id_listahijo(String p_id_listahijo) { this.p_id_listahijo = p_id_listahijo; }

    public String getP_descripcion_listahijo() { return p_descripcion_listahijo; }
    public void setP_descripcion_listahijo(String p_descripcion_listahijo) { this.p_descripcion_listahijo = p_descripcion_listahijo; }

    public Timestamp getP_fecha_creacion() { return p_fecha_creacion; }
    public void setP_fecha_creacion(Timestamp p_fecha_creacion) { this.p_fecha_creacion = p_fecha_creacion; }

    public String getP_usuario_creacion() { return p_usuario_creacion; }
    public void setP_usuario_creacion(String p_usuario_creacion) { this.p_usuario_creacion = p_usuario_creacion; }

    public Timestamp getP_fecha_modificacion() { return p_fecha_modificacion; }
    public void setP_fecha_modificacion(Timestamp p_fecha_modificacion) { this.p_fecha_modificacion = p_fecha_modificacion; }

    public String getP_usuario_modificacion() { return p_usuario_modificacion; }
    public void setP_usuario_modificacion(String p_usuario_modificacion) { this.p_usuario_modificacion = p_usuario_modificacion; }
}
