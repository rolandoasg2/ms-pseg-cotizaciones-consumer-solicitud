package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Item del REF CURSOR p_cursor:
 *  - p_nombre_compania_seguro
 *  - p_correo_compania_seguro
 *  - p_detalle_solicitud_cotizacion
 *  - p_correo_coordinador
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EnviarSolicitudCompaniasItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("p_nombre_compania_seguro")
    private String nombreCompaniaSeguro;

    @JsonProperty("p_correo_compania_seguro")
    private String correoCompaniaSeguro;

    @JsonProperty("p_detalle_solicitud_cotizacion")
    private String detalleSolicitudCotizacion;

    @JsonProperty("p_correo_coordinador")
    private String correoCoordinador;
}
