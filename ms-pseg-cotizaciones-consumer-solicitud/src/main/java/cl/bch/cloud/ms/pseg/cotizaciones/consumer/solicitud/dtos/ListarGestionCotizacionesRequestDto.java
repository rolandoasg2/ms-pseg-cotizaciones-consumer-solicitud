package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "p_id_usuario", "p_tipo_usuario" })
public class ListarGestionCotizacionesRequestDto {

    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario;

    public String getP_id_usuario() {
        return p_id_usuario;
    }
    public void setP_id_usuario(String p_id_usuario) {
        this.p_id_usuario = p_id_usuario;
    }

    public String getP_tipo_usuario() {
        return p_tipo_usuario;
    }
    public void setP_tipo_usuario(String p_tipo_usuario) {
        this.p_tipo_usuario = p_tipo_usuario;
    }

    @Override
    public String toString() {
        return "ListarGestionCotizacionesRequestDto{" +
                "p_id_usuario='" + p_id_usuario + '\'' +
                ", p_tipo_usuario='" + p_tipo_usuario + '\'' +
                '}';
    }
}
