package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

/** Request 1:1 con pcseSPListarCompaniasTipoSeguro. */
public class ListarCompaniasTipoSeguroRequestDto {

    //@NotNull
    //@JsonProperty("p_id_solicitud")
    //private Long p_id_solicitud;

    @NotNull
    @JsonProperty("p_rubro")
    private Long p_rubro;

    @NotNull
    @JsonProperty("p_tipo_seguro")
    private Long p_tipo_seguro;

    //public Long getP_id_solicitud() { return p_id_solicitud; }
    //public void setP_id_solicitud(Long p_id_solicitud) { this.p_id_solicitud = p_id_solicitud; }

    public Long getP_rubro() { return p_rubro; }
    public void setP_rubro(Long p_rubro) { this.p_rubro = p_rubro; }

    public Long getP_tipo_seguro() { return p_tipo_seguro; }
    public void setP_tipo_seguro(Long p_tipo_seguro) { this.p_tipo_seguro = p_tipo_seguro; }
}
