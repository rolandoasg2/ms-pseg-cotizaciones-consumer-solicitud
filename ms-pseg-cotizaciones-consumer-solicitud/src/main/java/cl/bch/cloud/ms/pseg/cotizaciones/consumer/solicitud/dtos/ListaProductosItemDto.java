package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Item devuelto por el cursor c_TipoSeguros.
 * Expone snake_case en JSON y usa camelCase internamente en Java.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class ListaProductosItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("id_rubro")
    private Long id_rubro;

    @JsonProperty("id_tipo_seguro")
    private Long id_tipo_seguro;

    @JsonProperty("nombre_tipo_seguro")
    private String nombre_tipo_seguro;

    @JsonProperty("producto_isol")
    private String producto_isol;

    @JsonProperty("estado_tipo_seguro")
    private String estado_tipo_seguro;

    // Fechas vienen como TO_CHAR 'YYYY-MM-DD'
    @JsonProperty("fecha_creacion")
    private String fecha_creacion;

    @JsonProperty("usuario_creacion")
    private String usuario_creacion;

    @JsonProperty("fecha_modificacion")
    private String fecha_modificacion;

    @JsonProperty("usuario_modificacion")
    private String usuario_modificacion;
}
