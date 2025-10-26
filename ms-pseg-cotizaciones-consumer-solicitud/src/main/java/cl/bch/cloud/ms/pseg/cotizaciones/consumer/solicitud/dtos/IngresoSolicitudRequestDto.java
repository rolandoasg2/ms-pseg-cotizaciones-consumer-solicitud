/*
 * =============================================================================
 * Banco de Chile — ms-pseg-cotizaciones-mantenedor
 * DTO           : IngresoSolicitudRequestDto
 * Descripción   : Representa el payload de entrada que se serializa tal cual a
 *                 p_json (CLOB) para el SP pcseSPIngresoSolicitud.
 * Notas         :
 *   - Campos en snake_case para mapear 1:1 con lo que consume el SP con JSON_VALUE.
 *   - Se eliminan 'asegurados' y 'beneficiarios' (el SP ya no los usa).
 *   - Se ignoran propiedades desconocidas por compatibilidad hacia atrás.
 * =============================================================================
 */
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.io.Serializable;

/**
 * DTO de entrada principal para el SP pcseSPIngresoSolicitud.
 * Contiene los parámetros del procedimiento y el cuerpo de la solicitud (p_json).
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class IngresoSolicitudRequestDto implements Serializable {

    private static final long serialVersionUID = 1L;

    // === Parámetros principales del SP ===
    @NotBlank
    @JsonProperty("p_id_usuario")
    private String p_id_usuario; // VARCHAR2

    @NotBlank
    @JsonProperty("p_tipo_usuario")
    private String p_tipo_usuario; // VARCHAR2
    

	@NotNull
	@JsonProperty("id_rubro")
	private Long idRubro;

	@NotNull
	@JsonProperty("id_tipo_seguro")
	private Long idTipoSeguro;


    // === Cuerpo completo de la solicitud (JSON que se envía como CLOB al SP) ===
   
    @Valid
    @JsonProperty("contratante")
    private ContratanteDto contratante;

    /**
     * Sub-DTO anidado que representa los datos del contratante.
     */

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @ToString
    @Builder
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContratanteDto implements Serializable {

        private static final long serialVersionUID = 1L;

        @NotBlank
        @JsonProperty("rut_contratante")
        private String rut_contratante;

        @JsonProperty("nombre_razon_social_contratante")
        private String nombre_razon_social_contratante;

        @JsonProperty("mail_contratante")
        private String mail_contratante;

        @JsonProperty("telefono_contratante")
        private String telefono_contratante;

        @JsonProperty("region_contratante")
        private String region_contratante;

        @JsonProperty("ciudad_contratante")
        private String ciudad_contratante;

        @JsonProperty("comuna_contratante")
        private String comuna_contratante;

        @JsonProperty("direccion_contratante")
        private String direccion_contratante;

        @JsonProperty("numero_dir_contratante")
        private String numero_dir_contratante;

        @JsonProperty("departamento_block_contratante")
        private String departamento_block_contratante;

        @JsonProperty("casa_contratante")
        private String casa_contratante;
    }
}
