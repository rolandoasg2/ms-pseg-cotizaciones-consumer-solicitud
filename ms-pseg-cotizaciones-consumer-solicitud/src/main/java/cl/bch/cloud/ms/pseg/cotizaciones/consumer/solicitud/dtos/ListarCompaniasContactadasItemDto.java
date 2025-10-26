package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Item del cursor de pcseSPlistarCompaniasContactadas.
 * Ajustado al SELECT del SP.
 */
@JsonPropertyOrder({
        "p_id_compania_seguro",
        "p_nombre_compania_seguro",
        "p_id_estado_cotizacion",
        "p_id_nombre_estado_cotizacion",
        "p_fecha_creacion_cotizacion",
        "p_id_fecha_envio_cotizacion",
        "p_id_fecha_recepcion_cotizacion",
        "p_id_fecha_aprob_recha_cotizacion",
        "p_id_detalle_solicitud_cotizacion",
        "p_id_moneda",
        "p_nombre_moneda",
        "p_valor_prima_neta",
        "p_valor_prima_afecta",
        "p_valor_prima_bruta",
        "p_id_medio_de_pago",
        "p_nombre_medio_de_pago",
        "p_id_banco",
        "p_nombre_banco",
        "p_id_tipo_cuenta",
        "p_nombre_tipo_cuenta",
        "p_nro_cuenta",
        "p_cantidad_cuotas",
        "p_fecha_inicio_vigencia",
        "p_fecha_termino_vigencia",
        "p_dia_vencimiento_primera_cuota",
        "p_dias_transcurridos",
        "p_id_cotizacion_compania",
        "p_ruta_cotizacion_compania",
        "p_id_cotizacion_propuesta",
        "p_ruta_cotizacion_propuesta",
        "p_fecha_creacion",
        "p_usuario_creacion",
        "p_fecha_modificacion",
        "p_usuario_modificacion"
})
public class ListarCompaniasContactadasItemDto {

    @JsonProperty("p_id_compania_seguro")
    private Long p_id_compania_seguro;

    @JsonProperty("p_nombre_compania_seguro")
    private String p_nombre_compania_seguro;

    @JsonProperty("p_id_estado_cotizacion")
    private Long p_id_estado_cotizacion;

    @JsonProperty("p_id_nombre_estado_cotizacion")
    private String p_id_nombre_estado_cotizacion;

    @JsonProperty("p_fecha_creacion_cotizacion")
    private OffsetDateTime p_fecha_creacion_cotizacion;

    @JsonProperty("p_id_fecha_envio_cotizacion")
    private OffsetDateTime p_id_fecha_envio_cotizacion;

    @JsonProperty("p_id_fecha_recepcion_cotizacion")
    private OffsetDateTime p_id_fecha_recepcion_cotizacion;

    @JsonProperty("p_id_fecha_aprob_recha_cotizacion")
    private OffsetDateTime p_id_fecha_aprob_recha_cotizacion;

    @JsonProperty("p_id_detalle_solicitud_cotizacion")
    private String p_id_detalle_solicitud_cotizacion;

    @JsonProperty("p_id_moneda")
    private Long p_id_moneda;

    @JsonProperty("p_nombre_moneda")
    private String p_nombre_moneda;

    @JsonProperty("p_valor_prima_neta")
    private BigDecimal p_valor_prima_neta;

    @JsonProperty("p_valor_prima_afecta")
    private BigDecimal p_valor_prima_afecta;

    @JsonProperty("p_valor_prima_bruta")
    private BigDecimal p_valor_prima_bruta;

    @JsonProperty("p_id_medio_de_pago")
    private Long p_id_medio_de_pago;

    @JsonProperty("p_nombre_medio_de_pago")
    private String p_nombre_medio_de_pago;

    @JsonProperty("p_id_banco")
    private Long p_id_banco;

    @JsonProperty("p_nombre_banco")
    private String p_nombre_banco;

    @JsonProperty("p_id_tipo_cuenta")
    private Long p_id_tipo_cuenta;

    @JsonProperty("p_nombre_tipo_cuenta")
    private String p_nombre_tipo_cuenta;

    @JsonProperty("p_nro_cuenta")
    private String p_nro_cuenta;

    @JsonProperty("p_cantidad_cuotas")
    private Long p_cantidad_cuotas;

    @JsonProperty("p_fecha_inicio_vigencia")
    private OffsetDateTime p_fecha_inicio_vigencia;

    @JsonProperty("p_fecha_termino_vigencia")
    private OffsetDateTime p_fecha_termino_vigencia;

    @JsonProperty("p_dia_vencimiento_primera_cuota")
    private OffsetDateTime p_dia_vencimiento_primera_cuota;

    @JsonProperty("p_dias_transcurridos")
    private Long p_dias_transcurridos;

    @JsonProperty("p_id_cotizacion_compania")
    private String p_id_cotizacion_compania;

    @JsonProperty("p_ruta_cotizacion_compania")
    private String p_ruta_cotizacion_compania;

    @JsonProperty("p_id_cotizacion_propuesta")
    private String p_id_cotizacion_propuesta;

    @JsonProperty("p_ruta_cotizacion_propuesta")
    private String p_ruta_cotizacion_propuesta;

    @JsonProperty("p_fecha_creacion")
    private OffsetDateTime p_fecha_creacion;

    @JsonProperty("p_usuario_creacion")
    private String p_usuario_creacion;

    @JsonProperty("p_fecha_modificacion")
    private OffsetDateTime p_fecha_modificacion;

    @JsonProperty("p_usuario_modificacion")
    private String p_usuario_modificacion;

    // Getters/Setters
    public Long getP_id_compania_seguro() { return p_id_compania_seguro; }
    public void setP_id_compania_seguro(Long v) { this.p_id_compania_seguro = v; }

    public String getP_nombre_compania_seguro() { return p_nombre_compania_seguro; }
    public void setP_nombre_compania_seguro(String v) { this.p_nombre_compania_seguro = v; }

    public Long getP_id_estado_cotizacion() { return p_id_estado_cotizacion; }
    public void setP_id_estado_cotizacion(Long v) { this.p_id_estado_cotizacion = v; }

    public String getP_id_nombre_estado_cotizacion() { return p_id_nombre_estado_cotizacion; }
    public void setP_id_nombre_estado_cotizacion(String v) { this.p_id_nombre_estado_cotizacion = v; }

    public OffsetDateTime getP_fecha_creacion_cotizacion() { return p_fecha_creacion_cotizacion; }
    public void setP_fecha_creacion_cotizacion(OffsetDateTime v) { this.p_fecha_creacion_cotizacion = v; }

    public OffsetDateTime getP_id_fecha_envio_cotizacion() { return p_id_fecha_envio_cotizacion; }
    public void setP_id_fecha_envio_cotizacion(OffsetDateTime v) { this.p_id_fecha_envio_cotizacion = v; }

    public OffsetDateTime getP_id_fecha_recepcion_cotizacion() { return p_id_fecha_recepcion_cotizacion; }
    public void setP_id_fecha_recepcion_cotizacion(OffsetDateTime v) { this.p_id_fecha_recepcion_cotizacion = v; }

    public OffsetDateTime getP_id_fecha_aprob_recha_cotizacion() { return p_id_fecha_aprob_recha_cotizacion; }
    public void setP_id_fecha_aprob_recha_cotizacion(OffsetDateTime v) { this.p_id_fecha_aprob_recha_cotizacion = v; }

    public String getP_id_detalle_solicitud_cotizacion() { return p_id_detalle_solicitud_cotizacion; }
    public void setP_id_detalle_solicitud_cotizacion(String v) { this.p_id_detalle_solicitud_cotizacion = v; }

    public Long getP_id_moneda() { return p_id_moneda; }
    public void setP_id_moneda(Long v) { this.p_id_moneda = v; }

    public String getP_nombre_moneda() { return p_nombre_moneda; }
    public void setP_nombre_moneda(String v) { this.p_nombre_moneda = v; }

    public BigDecimal getP_valor_prima_neta() { return p_valor_prima_neta; }
    public void setP_valor_prima_neta(BigDecimal v) { this.p_valor_prima_neta = v; }

    public BigDecimal getP_valor_prima_afecta() { return p_valor_prima_afecta; }
    public void setP_valor_prima_afecta(BigDecimal v) { this.p_valor_prima_afecta = v; }

    public BigDecimal getP_valor_prima_bruta() { return p_valor_prima_bruta; }
    public void setP_valor_prima_bruta(BigDecimal v) { this.p_valor_prima_bruta = v; }

    public Long getP_id_medio_de_pago() { return p_id_medio_de_pago; }
    public void setP_id_medio_de_pago(Long v) { this.p_id_medio_de_pago = v; }

    public String getP_nombre_medio_de_pago() { return p_nombre_medio_de_pago; }
    public void setP_nombre_medio_de_pago(String v) { this.p_nombre_medio_de_pago = v; }

    public Long getP_id_banco() { return p_id_banco; }
    public void setP_id_banco(Long v) { this.p_id_banco = v; }

    public String getP_nombre_banco() { return p_nombre_banco; }
    public void setP_nombre_banco(String v) { this.p_nombre_banco = v; }

    public Long getP_id_tipo_cuenta() { return p_id_tipo_cuenta; }
    public void setP_id_tipo_cuenta(Long v) { this.p_id_tipo_cuenta = v; }

    public String getP_nombre_tipo_cuenta() { return p_nombre_tipo_cuenta; }
    public void setP_nombre_tipo_cuenta(String v) { this.p_nombre_tipo_cuenta = v; }

    public String getP_nro_cuenta() { return p_nro_cuenta; }
    public void setP_nro_cuenta(String v) { this.p_nro_cuenta = v; }

    public Long getP_cantidad_cuotas() { return p_cantidad_cuotas; }
    public void setP_cantidad_cuotas(Long v) { this.p_cantidad_cuotas = v; }

    public OffsetDateTime getP_fecha_inicio_vigencia() { return p_fecha_inicio_vigencia; }
    public void setP_fecha_inicio_vigencia(OffsetDateTime v) { this.p_fecha_inicio_vigencia = v; }

    public OffsetDateTime getP_fecha_termino_vigencia() { return p_fecha_termino_vigencia; }
    public void setP_fecha_termino_vigencia(OffsetDateTime v) { this.p_fecha_termino_vigencia = v; }

    public OffsetDateTime getP_dia_vencimiento_primera_cuota() { return p_dia_vencimiento_primera_cuota; }
    public void setP_dia_vencimiento_primera_cuota(OffsetDateTime v) { this.p_dia_vencimiento_primera_cuota = v; }

    public Long getP_dias_transcurridos() { return p_dias_transcurridos; }
    public void setP_dias_transcurridos(Long v) { this.p_dias_transcurridos = v; }

    public String getP_id_cotizacion_compania() { return p_id_cotizacion_compania; }
    public void setP_id_cotizacion_compania(String v) { this.p_id_cotizacion_compania = v; }

    public String getP_ruta_cotizacion_compania() { return p_ruta_cotizacion_compania; }
    public void setP_ruta_cotizacion_compania(String v) { this.p_ruta_cotizacion_compania = v; }

    public String getP_id_cotizacion_propuesta() { return p_id_cotizacion_propuesta; }
    public void setP_id_cotizacion_propuesta(String v) { this.p_id_cotizacion_propuesta = v; }

    public String getP_ruta_cotizacion_propuesta() { return p_ruta_cotizacion_propuesta; }
    public void setP_ruta_cotizacion_propuesta(String v) { this.p_ruta_cotizacion_propuesta = v; }

    public OffsetDateTime getP_fecha_creacion() { return p_fecha_creacion; }
    public void setP_fecha_creacion(OffsetDateTime v) { this.p_fecha_creacion = v; }

    public String getP_usuario_creacion() { return p_usuario_creacion; }
    public void setP_usuario_creacion(String v) { this.p_usuario_creacion = v; }

    public OffsetDateTime getP_fecha_modificacion() { return p_fecha_modificacion; }
    public void setP_fecha_modificacion(OffsetDateTime v) { this.p_fecha_modificacion = v; }

    public String getP_usuario_modificacion() { return p_usuario_modificacion; }
    public void setP_usuario_modificacion(String v) { this.p_usuario_modificacion = v; }
}
