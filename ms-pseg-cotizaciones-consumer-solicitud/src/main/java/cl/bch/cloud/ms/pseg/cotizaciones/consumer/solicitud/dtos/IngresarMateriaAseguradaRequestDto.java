package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class IngresarMateriaAseguradaRequestDto {

    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @JsonProperty("p_id_rubro")
    private Long p_id_rubro;

    @JsonProperty("p_id_tipo_seguro")
    private Long p_id_tipo_seguro;

    // Este arreglo será serializado como: { "items": [ {...}, {...} ] }
    @JsonProperty("items")
    private List<IngresarMateriaAseguradaItemDto> items;

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public Long getP_id_rubro() { return p_id_rubro; }
    public void setP_id_rubro(Long p_id_rubro) { this.p_id_rubro = p_id_rubro; }

    public Long getP_id_tipo_seguro() { return p_id_tipo_seguro; }
    public void setP_id_tipo_seguro(Long p_id_tipo_seguro) { this.p_id_tipo_seguro = p_id_tipo_seguro; }

    public List<IngresarMateriaAseguradaItemDto> getItems() { return items; }
    public void setItems(List<IngresarMateriaAseguradaItemDto> items) { this.items = items; }
}
