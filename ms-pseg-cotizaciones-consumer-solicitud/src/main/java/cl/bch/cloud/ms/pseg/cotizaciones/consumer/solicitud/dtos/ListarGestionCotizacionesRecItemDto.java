package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.ALWAYS)
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE
)
// Orden de salida igual al SELECT del SP
@JsonPropertyOrder({
        "p_id_Solicitud",
        "p_rut_contratante",
        "p_nombre_contratante",
        "p_idrubro",
        "p_nombre_rubro",
        "p_id_tipo_seguro",
        "p_nombre_tipo_seguro",
        "p_fecha_creacion",
        "p_fecha_envio_coordinador",
        "p_fecha_aprobar_solicitud",
        "p_fecha_emision_propuesta",
        "p_fecha_aceptacion_solicitud",
        "p_fecha_rechazo_solicitud",
        "p_fecha_anulacion_solicitud",
        "p_id_estado_solicitud",
        "p_nombre_estado",
        "p_sla",
        "p_id_compania_seguro",
        "nombre_compania_seguro",
        "p_id_estado_cotizacion",
        "nombre_estado_cotizacion",
        "p_fecha_creacion_cotizacion",
        "p_valor_prima_bruta",
        "p_valor_prima_neta",
        "p_fecha_inicio_vigencia",
        "p_fecha_termino_vigencia"
})
public class ListarGestionCotizacionesRecItemDto implements Serializable {
    @Serial private static final long serialVersionUID = 1L;

    @JsonProperty("p_id_Solicitud")             private Long       idSolicitud;
    @JsonProperty("p_rut_contratante")          private String     rutContratante;
    @JsonProperty("p_nombre_contratante")       private String     nombreContratante;
    @JsonProperty("p_idrubro")                  private Long       idRubro;
    @JsonProperty("p_nombre_rubro")             private String     nombreRubro;
    @JsonProperty("p_id_tipo_seguro")           private Long       idTipoSeguro;
    @JsonProperty("p_nombre_tipo_seguro")       private String     nombreTipoSeguro;

    // Fechas del encabezado de la solicitud (como String formateado)
    @JsonProperty("p_fecha_creacion")           private String     fechaCreacion;
    @JsonProperty("p_fecha_envio_coordinador")  private String     fechaEnvioCoordinador;
    @JsonProperty("p_fecha_aprobar_solicitud")  private String     fechaAprobarSolicitud;
    @JsonProperty("p_fecha_emision_propuesta")  private String     fechaEmisionPropuesta;
    @JsonProperty("p_fecha_aceptacion_solicitud") private String   fechaAceptacionSolicitud;
    @JsonProperty("p_fecha_rechazo_solicitud")  private String     fechaRechazoSolicitud;
    @JsonProperty("p_fecha_anulacion_solicitud") private String    fechaAnulacionSolicitud;

    @JsonProperty("p_id_estado_solicitud")      private Long       idEstadoSolicitud;
    @JsonProperty("p_nombre_estado")            private String     nombreEstado;
    @JsonProperty("p_sla")                      private String     sla;

    // Campos de la cotización (misma fila)
    @JsonProperty("p_id_compania_seguro")       private Integer    idCompaniaSeguro;
    @JsonProperty("nombre_compania_seguro")     private String     nombreCompaniaSeguro;
    @JsonProperty("p_id_estado_cotizacion")     private Integer    idEstadoCotizacion;
    @JsonProperty("nombre_estado_cotizacion")   private String     nombreEstadoCotizacion;

    @JsonProperty("p_fecha_creacion_cotizacion") private String    fechaCreacionCotizacion;
    @JsonProperty("p_valor_prima_bruta")         private BigDecimal valorPrimaBruta;
    @JsonProperty("p_valor_prima_neta")          private BigDecimal valorPrimaNeta;
    @JsonProperty("p_fecha_inicio_vigencia")     private String     fechaInicioVigencia;
    @JsonProperty("p_fecha_termino_vigencia")    private String     fechaTerminoVigencia;
}
