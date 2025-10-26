package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

	public class RegistrarRespuestaCompaniaRequestDto {

		@JsonProperty("p_id_solicitud")
	    private Long p_id_solicitud;

	    @JsonProperty("p_id_compania_seguro")
	    private Long p_id_compania_seguro;

	    @JsonProperty("p_id_moneda")
	    private Long p_id_moneda;

	    @JsonProperty("p_valor_prima_neta")
	    private Long p_valor_prima_neta;

	    @JsonProperty("p_valor_prima_afecta")
	    private Long p_valor_prima_afecta;

	    @JsonProperty("p_valor_prima_bruta")
	    private Long p_valor_prima_bruta;

	    @JsonProperty("p_id_medio_de_pago")
	    private Long p_id_medio_de_pago;

	    @JsonProperty("p_id_banco")
	    private Long p_id_banco;

	    @JsonProperty("p_id_tipo_cuenta")
	    private Long p_id_tipo_cuenta;

	    @JsonProperty("p_nro_cuenta")
	    private String p_nro_cuenta;

	    @JsonProperty("p_cantidad_cuotas")
	    private Long p_cantidad_cuotas;

	    @JsonProperty("p_fecha_inicio_vigencia")
	    private Date p_fecha_inicio_vigencia;

	    @JsonProperty("p_fecha_termino_vigencia")
	    private Date p_fecha_termino_vigencia;

	    @JsonProperty("p_dia_vencimiento_primera_cuota")
	    private Date p_dia_vencimiento_primera_cuota;

	    @JsonProperty("p_id_cotizacion_compania")
	    private String p_id_cotizacion_compania;

	    @JsonProperty("p_ruta_cotizacion_compania")
	    private String p_ruta_cotizacion_compania;

	    @JsonProperty("p_id_cotizacion_propuesta")
	    private String p_id_cotizacion_propuesta;

	    @JsonProperty("p_ruta_cotizacion_propuesta")
	    private String p_ruta_cotizacion_propuesta;

	    @JsonProperty("p_id_usuario")
	    private String p_id_usuario;

	    @JsonProperty("p_tipo_usuario")
	    private String p_tipo_usuario;

	    // ===========================
	    // Getters y Setters
	    // ===========================

	    public Long getP_id_solicitud() { return p_id_solicitud; }
	    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

	    public Long getP_id_compania_seguro() { return p_id_compania_seguro; }
	    public void setP_id_compania_seguro(Long p_id_compania_seguro) { this.p_id_compania_seguro = p_id_compania_seguro; }

	    public Long getP_id_moneda() { return p_id_moneda; }
	    public void setP_id_moneda(Long p_id_moneda) { this.p_id_moneda = p_id_moneda; }

	    public Long getP_valor_prima_neta() { return p_valor_prima_neta; }
	    public void setP_valor_prima_neta(Long p_valor_prima_neta) { this.p_valor_prima_neta = p_valor_prima_neta; }

	    public Long getP_valor_prima_afecta() { return p_valor_prima_afecta; }
	    public void setP_valor_prima_afecta(Long p_valor_prima_afecta) { this.p_valor_prima_afecta = p_valor_prima_afecta; }

	    public Long getP_valor_prima_bruta() { return p_valor_prima_bruta; }
	    public void setP_valor_prima_bruta(Long p_valor_prima_bruta) { this.p_valor_prima_bruta = p_valor_prima_bruta; }

	    public Long getP_id_medio_de_pago() { return p_id_medio_de_pago; }
	    public void setP_id_medio_de_pago(Long p_id_medio_de_pago) { this.p_id_medio_de_pago = p_id_medio_de_pago; }

	    public Long getP_id_banco() { return p_id_banco; }
	    public void setP_id_banco(Long p_id_banco) { this.p_id_banco = p_id_banco; }

	    public Long getP_id_tipo_cuenta() { return p_id_tipo_cuenta; }
	    public void setP_id_tipo_cuenta(Long p_id_tipo_cuenta) { this.p_id_tipo_cuenta = p_id_tipo_cuenta; }

	    public String getP_nro_cuenta() { return p_nro_cuenta; }
	    public void setP_nro_cuenta(String p_nro_cuenta) { this.p_nro_cuenta = p_nro_cuenta; }

	    public Long getP_cantidad_cuotas() { return p_cantidad_cuotas; }
	    public void setP_cantidad_cuotas(Long p_cantidad_cuotas) { this.p_cantidad_cuotas = p_cantidad_cuotas; }

	    public Date getP_fecha_inicio_vigencia() { return p_fecha_inicio_vigencia; }
	    public void setP_fecha_inicio_vigencia(Date p_fecha_inicio_vigencia) { this.p_fecha_inicio_vigencia = p_fecha_inicio_vigencia; }

	    public Date getP_fecha_termino_vigencia() { return p_fecha_termino_vigencia; }
	    public void setP_fecha_termino_vigencia(Date p_fecha_termino_vigencia) { this.p_fecha_termino_vigencia = p_fecha_termino_vigencia; }

	    public Date getP_dia_vencimiento_primera_cuota() { return p_dia_vencimiento_primera_cuota; }
	    public void setP_dia_vencimiento_primera_cuota(Date p_dia_vencimiento_primera_cuota) { this.p_dia_vencimiento_primera_cuota = p_dia_vencimiento_primera_cuota; }

	    public String getP_id_cotizacion_compania() { return p_id_cotizacion_compania; }
	    public void setP_id_cotizacion_compania(String p_id_cotizacion_compania) { this.p_id_cotizacion_compania = p_id_cotizacion_compania; }

	    public String getP_ruta_cotizacion_compania() { return p_ruta_cotizacion_compania; }
	    public void setP_ruta_cotizacion_compania(String p_ruta_cotizacion_compania) { this.p_ruta_cotizacion_compania = p_ruta_cotizacion_compania; }

	    public String getP_id_cotizacion_propuesta() { return p_id_cotizacion_propuesta; }
	    public void setP_id_cotizacion_propuesta(String p_id_cotizacion_propuesta) { this.p_id_cotizacion_propuesta = p_id_cotizacion_propuesta; }

	    public String getP_ruta_cotizacion_propuesta() { return p_ruta_cotizacion_propuesta; }
	    public void setP_ruta_cotizacion_propuesta(String p_ruta_cotizacion_propuesta) { this.p_ruta_cotizacion_propuesta = p_ruta_cotizacion_propuesta; }

	    public String getP_id_usuario() { return p_id_usuario; }
	    public void setP_id_usuario(String p_id_usuario) { this.p_id_usuario = p_id_usuario; }

	    public String getP_tipo_usuario() { return p_tipo_usuario; }
	    public void setP_tipo_usuario(String p_tipo_usuario) { this.p_tipo_usuario = p_tipo_usuario; }
	}


