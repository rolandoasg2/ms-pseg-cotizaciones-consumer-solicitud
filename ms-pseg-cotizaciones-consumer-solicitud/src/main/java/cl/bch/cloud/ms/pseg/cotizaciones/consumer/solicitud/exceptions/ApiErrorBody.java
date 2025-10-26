package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serial;
import java.io.Serializable;

/**
 * Body mínimo para respuestas de error:
 *   { "codigo": <int>, "mensaje": "<texto>" }
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiErrorBody implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("codigo")
    private final int codigo;

    @JsonProperty("mensaje")
    private final String mensaje;

    public ApiErrorBody(final int codigo, final String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public int getCodigo() { return codigo; }
    public String getMensaje() { return mensaje; }

    /** Sanitiza para evitar log forging/inyección al reusar mensajes. */
    public static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replace('\r', ' ')
                          .replace('\n', ' ')
                          .replace('\t', ' ')
                          .trim();
        return (t.length() > 300) ? t.substring(0, 300) + "…" : t;
    }
}
