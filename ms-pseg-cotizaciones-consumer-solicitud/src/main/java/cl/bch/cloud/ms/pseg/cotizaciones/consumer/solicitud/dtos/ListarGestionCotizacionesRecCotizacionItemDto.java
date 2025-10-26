package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.math.BigDecimal;

/**
 * Ítem de cotización dentro de cada solicitud (ps_cursorRec reagrupado).
 */
@JsonPropertyOrder({
        "id_compania_seguro",
        "nombre_compania_seguro",
        "id_estado_cotizacion",
        "nombre_estado_cotizacion",
        "fecha_creacion_cotizacion",
        "valor_prima_bruta",
        "valor_prima_neta",
        "fecha_inicio_vigencia",
        "fecha_termino_vigencia"
})
public class ListarGestionCotizacionesRecCotizacionItemDto {

    @JsonProperty("id_compania_seguro")
    private Integer idCompaniaSeguro;

    @JsonProperty("nombre_compania_seguro")
    private String  nombreCompaniaSeguro; // OPCIONAL

    @JsonProperty("id_estado_cotizacion")
    private Integer idEstadoCotizacion;

    @JsonProperty("nombre_estado_cotizacion")
    private String  nombreEstadoCotizacion; // OPCIONAL

    @JsonProperty("fecha_creacion_cotizacion")
    private String  fechaCreacionCotizacion;

    @JsonProperty("valor_prima_bruta")
    private BigDecimal valorPrimaBruta;

    @JsonProperty("valor_prima_neta")
    private BigDecimal valorPrimaNeta;

    @JsonProperty("fecha_inicio_vigencia")
    private String  fechaInicioVigencia;

    @JsonProperty("fecha_termino_vigencia")
    private String  fechaTerminoVigencia;

    public Integer getIdCompaniaSeguro() { return idCompaniaSeguro; }
    public void setIdCompaniaSeguro(final Integer idCompaniaSeguro) { this.idCompaniaSeguro = idCompaniaSeguro; }

    public String getNombreCompaniaSeguro() { return nombreCompaniaSeguro; }
    public void setNombreCompaniaSeguro(final String nombreCompaniaSeguro) { this.nombreCompaniaSeguro = nombreCompaniaSeguro; }

    public Integer getIdEstadoCotizacion() { return idEstadoCotizacion; }
    public void setIdEstadoCotizacion(final Integer idEstadoCotizacion) { this.idEstadoCotizacion = idEstadoCotizacion; }

    public String getNombreEstadoCotizacion() { return nombreEstadoCotizacion; }
    public void setNombreEstadoCotizacion(final String nombreEstadoCotizacion) { this.nombreEstadoCotizacion = nombreEstadoCotizacion; }

    public String getFechaCreacionCotizacion() { return fechaCreacionCotizacion; }
    public void setFechaCreacionCotizacion(final String fechaCreacionCotizacion) { this.fechaCreacionCotizacion = fechaCreacionCotizacion; }

    public BigDecimal getValorPrimaBruta() { return valorPrimaBruta; }
    public void setValorPrimaBruta(final BigDecimal valorPrimaBruta) { this.valorPrimaBruta = valorPrimaBruta; }

    public BigDecimal getValorPrimaNeta() { return valorPrimaNeta; }
    public void setValorPrimaNeta(final BigDecimal valorPrimaNeta) { this.valorPrimaNeta = valorPrimaNeta; }

    public String getFechaInicioVigencia() { return fechaInicioVigencia; }
    public void setFechaInicioVigencia(final String fechaInicioVigencia) { this.fechaInicioVigencia = fechaInicioVigencia; }

    public String getFechaTerminoVigencia() { return fechaTerminoVigencia; }
    public void setFechaTerminoVigencia(final String fechaTerminoVigencia) { this.fechaTerminoVigencia = fechaTerminoVigencia; }
}
