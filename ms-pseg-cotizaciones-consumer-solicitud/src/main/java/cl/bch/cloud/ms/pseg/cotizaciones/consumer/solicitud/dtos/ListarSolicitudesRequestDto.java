package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO de entrada para /listarSolicitudes.
 * Se envía por querystring, pero lo usamos internamente para traspasar al service/repository.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListarSolicitudesRequestDto {

    @JsonProperty("p_id_usuario")
    private String p_id_usuario;

    /** Formato dd/MM/yyyy (ej. "23/09/2025"). */
    @JsonProperty("p_fecha")
    private String p_fecha;

    /** 'E' | 'C' | 'S' */
    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario;

    public String getP_id_usuario() { return p_id_usuario; }
    public void setP_id_usuario(String p_id_usuario) { this.p_id_usuario = p_id_usuario; }

    public String getP_fecha() { return p_fecha; }
    public void setP_fecha(String p_fecha) { this.p_fecha = p_fecha; }

    public String getP_tipo_usuario() { return p_tipo_usuario; }
    public void setP_tipo_usuario(String p_tipo_usuario) { this.p_tipo_usuario = p_tipo_usuario; }
}
