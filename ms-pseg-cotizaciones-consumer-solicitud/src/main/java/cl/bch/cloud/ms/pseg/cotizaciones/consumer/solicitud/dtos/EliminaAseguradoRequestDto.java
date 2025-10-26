package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EliminaAseguradoRequestDto {

   // @JsonProperty("p_id_ejecutivo_banco")
   // private String p_id_ejecutivo_banco;

    @JsonProperty("p_id_solicitud")
    private Long p_id_solicitud;

    @JsonProperty("p_rut_asegurado")
    private String p_rut_asegurado;

   // public String getP_id_ejecutivo_banco() { return p_id_ejecutivo_banco; }
   // public void setP_id_ejecutivo_banco(String v) { this.p_id_ejecutivo_banco = v; }

    public Long getP_id_solicitud() { return p_id_solicitud; }
    public void setP_id_solicitud(Long v) { this.p_id_solicitud = v; }

    public String getP_rut_asegurado() { return p_rut_asegurado; }
    public void setP_rut_asegurado(String v) { this.p_rut_asegurado = v; }
}
