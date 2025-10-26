package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * Item del cursor de pcseSPListarTipoCuenta
 * Orden del SELECT del SP:
 *   0) id_tipo_cuenta (NUMBER)
 *   1) nombre_tipo_cuenta (VARCHAR2)
 *   2) fecha_creacion (TO_CHAR 'YYYY-MM-DD') -> String
 *   3) usuario_creacion (VARCHAR2)
 *   4) fecha_modificacion (TO_CHAR 'YYYY-MM-DD') -> String
 *   5) usuario_modificacion (VARCHAR2)
 */
@JsonPropertyOrder({
        "id_tipo_cuenta",
        "nombre_tipo_cuenta",
        "fecha_creacion",
        "usuario_creacion",
        "fecha_modificacion",
        "usuario_modificacion"
})
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor   // estándar: ctor vacío generado por Lombok
@AllArgsConstructor  // ctor con todos los campos (útil para tests/builders)
public class ListarTipoCuentaItemDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // Mantener nombres EXACTOS (snake_case) para no romper integraciones
    private Long   id_tipo_cuenta;
    private String nombre_tipo_cuenta;
    private String fecha_creacion;
    private String usuario_creacion;
    private String fecha_modificacion;
    private String usuario_modificacion;
}
