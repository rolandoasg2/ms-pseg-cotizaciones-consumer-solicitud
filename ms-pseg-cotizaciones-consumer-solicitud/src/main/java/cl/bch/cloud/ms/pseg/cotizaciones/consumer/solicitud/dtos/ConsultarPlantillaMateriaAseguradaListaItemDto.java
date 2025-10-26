package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@ToString
@Builder
@JsonPropertyOrder({
    "p_id_listahijo",
    "p_descripcion_listahijo"
})
@JsonAutoDetect(
    fieldVisibility   = JsonAutoDetect.Visibility.NONE,   // no serializar campos
    getterVisibility  = JsonAutoDetect.Visibility.NONE,   // no serializar getters “normales”
    isGetterVisibility= JsonAutoDetect.Visibility.NONE
)
public class ConsultarPlantillaMateriaAseguradaListaItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // Campos internos (no expuestos)
    private Long   idListahijo;
    private String descripcionListahijo;

    // === ÚNICAS propiedades JSON que se exponen ===
    @JsonProperty("p_id_listahijo")
    public Long getP_id_listahijo() { return idListahijo; }

    @JsonProperty("p_descripcion_listahijo")
    public String getP_descripcion_listahijo() { return descripcionListahijo; }

    // === Getters de uso interno para el repositorio (no JSON) ===
    @JsonIgnore
    public Long getIdListahijo() { return idListahijo; }

    @JsonIgnore
    public String getDescripcionListahijo() { return descripcionListahijo; }
}
