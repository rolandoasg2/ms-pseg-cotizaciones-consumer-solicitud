package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.ALWAYS)
// Serializar solo campos para evitar duplicados pnro* en camelCase
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE
)
@JsonPropertyOrder({
        "codigo", "mensaje",
        "ps_cursorRec", "ps_cursorPen", "ps_cursorProGen", "ps_cursorProFir",
        "p_nro_cotiz_reg", "p_nro_prop_pend", "p_nro_prop_gene", "p_nro_prop_firm",
        "vcEstado", "vcEstadoCreacion"
})
public class ListarGestionCotizacionesResponseDto implements Serializable {

    @Serial private static final long serialVersionUID = 1L;

    @Builder.Default
    private Integer codigo = 200;

    @Builder.Default
    private String mensaje = "OK";

    @JsonProperty("ps_cursorRec")
    @Builder.Default
    private List<ListarGestionCotizacionesRecItemDto> psCursorRec = new ArrayList<>();

    @JsonProperty("ps_cursorPen")
    @Builder.Default
    private List<ListarGestionCotizacionesPenItemDto> psCursorPen = new ArrayList<>();

    @JsonProperty("ps_cursorProGen")
    @Builder.Default
    private List<ListarGestionCotizacionesProGenItemDto> psCursorProGen = new ArrayList<>();

    @JsonProperty("ps_cursorProFir")
    @Builder.Default
    private List<ListarGestionCotizacionesProFirItemDto> psCursorProFir = new ArrayList<>();

    @JsonProperty("p_nro_cotiz_reg")
    private Integer pNroCotizReg;

    @JsonProperty("p_nro_prop_pend")
    private Integer pNroPropPend;

    @JsonProperty("p_nro_prop_gene")
    private Integer pNroPropGene;

    @JsonProperty("p_nro_prop_firm")
    private Integer pNroPropFirm;

    @JsonProperty("vcEstado")
    private String vcEstado;

    @JsonProperty("vcEstadoCreacion")
    private String vcEstadoCreacion;
}
