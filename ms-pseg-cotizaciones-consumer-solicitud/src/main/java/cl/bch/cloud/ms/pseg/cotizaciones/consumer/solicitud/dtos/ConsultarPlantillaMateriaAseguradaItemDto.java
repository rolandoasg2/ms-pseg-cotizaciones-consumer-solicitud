package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Ítem del cursor principal de la plantilla de materia asegurada.
 * Expone snake_case en JSON (p_*) y usa camelCase internamente.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonPropertyOrder({
        "p_id_rubro",
        "p_id_tipo_seguro",
        "p_id_seccion",
        "p_descripcion_seccion",
        "p_id_linea",
        "p_id_posicion",
        "p_tipo_dato",
        "p_lista",                 // inmediatamente después de p_tipo_dato
        "p_valor_dato",
        "p_largo_dato",
        "p_decimales_dato",
        "p_id_listapadre",
        "p_descripcion_listapadre",
        "p_fecha_creacion",
        "p_usuario_creacion",
        "p_fecha_modificacion",
        "p_usuario_modificacion"
})
public class ConsultarPlantillaMateriaAseguradaItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("p_id_rubro")
    private Long idRubro;

    @JsonProperty("p_id_tipo_seguro")
    private Long idTipoSeguro;

    @JsonProperty("p_id_seccion")
    private Long idSeccion;

    @JsonProperty("p_descripcion_seccion")
    private String descripcionSeccion;

    @JsonProperty("p_id_linea")
    private Integer idLinea;

    @JsonProperty("p_id_posicion")
    private Integer idPosicion;

    @JsonProperty("p_tipo_dato")
    private String tipoDato;

    @JsonProperty("p_valor_dato")
    private String valorDato;

    @JsonProperty("p_largo_dato")
    private Integer largoDato;

    @JsonProperty("p_decimales_dato")
    private Integer decimalesDato;

    @JsonProperty("p_id_listapadre")
    private Long idListapadre;

    @JsonProperty("p_descripcion_listapadre")
    private String descripcionListapadre;

    @JsonProperty("p_fecha_creacion")
    private String fechaCreacion;

    @JsonProperty("p_usuario_creacion")
    private String usuarioCreacion;

    @JsonProperty("p_fecha_modificacion")
    private String fechaModificacion;

    @JsonProperty("p_usuario_modificacion")
    private String usuarioModificacion;

    /**
     * Lista debe serializarse como [] cuando no hay elementos.
     * Con @Builder.Default garantizamos que nunca sea null al construir con builder().
     */
    @Builder.Default
    @JsonProperty("p_lista")
    private List<ConsultarPlantillaMateriaAseguradaListaItemDto> lista = new ArrayList<>();
}
