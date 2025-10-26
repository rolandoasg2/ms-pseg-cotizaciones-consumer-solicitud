package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Item del arreglo $.items[*] que consume JSON_TABLE en el SP.
 * Claves esperadas por el SP:
 *  p_id_seccion, p_id_linea, p_id_posicion, p_tipo_dato, p_valor_dato,
 *  p_largo_dato, p_decimales_dato, p_id_listapadre, p_usuario_creacion
 */

@JsonPropertyOrder({
        "p_id_seccion",
        "p_id_linea",
        "p_id_posicion",
        "p_tipo_dato",
        "p_valor_dato",
        "p_largo_dato",
        "p_decimales_dato",
        "p_id_listapadre",
        "p_usuario_creacion"
})
public class IngresarMateriaAseguradaItemDto {

    @JsonProperty("p_id_seccion")
    private Long p_id_seccion;

    @JsonProperty("p_id_linea")
    private Long p_id_linea;

    @JsonProperty("p_id_posicion")
    private Long p_id_posicion;

    @JsonProperty("p_tipo_dato")
    private String p_tipo_dato;

    @JsonProperty("p_valor_dato")
    private String p_valor_dato;

    @JsonProperty("p_largo_dato")
    private Integer p_largo_dato;

    @JsonProperty("p_decimales_dato")
    private Integer p_decimales_dato;

    @JsonProperty("p_id_listapadre")
    private String p_id_listapadre;

    @JsonProperty("p_usuario_creacion")
    private String p_usuario_creacion;

    public Long getP_id_seccion() { return p_id_seccion; }
    public void setP_id_seccion(Long p_id_seccion) { this.p_id_seccion = p_id_seccion; }

    public Long getP_id_linea() { return p_id_linea; }
    public void setP_id_linea(Long p_id_linea) { this.p_id_linea = p_id_linea; }

    public Long getP_id_posicion() { return p_id_posicion; }
    public void setP_id_posicion(Long p_id_posicion) { this.p_id_posicion = p_id_posicion; }

    public String getP_tipo_dato() { return p_tipo_dato; }
    public void setP_tipo_dato(String p_tipo_dato) { this.p_tipo_dato = p_tipo_dato; }

    public String getP_valor_dato() { return p_valor_dato; }
    public void setP_valor_dato(String p_valor_dato) { this.p_valor_dato = p_valor_dato; }

    public Integer getP_largo_dato() { return p_largo_dato; }
    public void setP_largo_dato(Integer p_largo_dato) { this.p_largo_dato = p_largo_dato; }

    public Integer getP_decimales_dato() { return p_decimales_dato; }
    public void setP_decimales_dato(Integer p_decimales_dato) { this.p_decimales_dato = p_decimales_dato; }

    public String getP_id_listapadre() { return p_id_listapadre; }
    public void setP_id_listapadre(String p_id_listapadre) { this.p_id_listapadre = p_id_listapadre; }

    public String getP_usuario_creacion() { return p_usuario_creacion; }
    public void setP_usuario_creacion(String p_usuario_creacion) { this.p_usuario_creacion = p_usuario_creacion; }
}
