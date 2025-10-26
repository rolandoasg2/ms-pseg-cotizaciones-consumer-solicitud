package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;

/**
 * =============================================================================
 * Excepción de negocio/técnica de la app.
 * NO mezclar aquí campos propios de SP (vcEstado/vcEstadoCreacion).
 *
 * ¿Dónde “vive” el 500/400?
 * - Si construyes con MsgErrorEnum, el código sale de msg.getHttpStatus().value() ← (aquí queda 500/400).
 * - Si construyes con (message, httpCode, internalCode), tú decides el httpCode.
 * =============================================================================
 */
public class PlataformaBaseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** Código de negocio expuesto en el body (p.ej. 400/404/500). */
    private final int httpCode;

    /** Código interno para trazabilidad (catalogable). */
    private final String internalCode;

    // ====== Constructores existentes (retro-compatibles) ======

    public PlataformaBaseException(final String message, final int httpCode, final String internalCode) {
        super(message);
        this.httpCode = httpCode;
        this.internalCode = internalCode;
    }

    public PlataformaBaseException(final String message, final Throwable cause,
                                   final int httpCode, final String internalCode) {
        super(message, cause);
        this.httpCode = httpCode;
        this.internalCode = internalCode;
    }

    // ====== Nuevos constructores basados en catálogo (recomendados) ======
    // Aquí el 500/400 “viven” en el enum (msg.getHttpStatus().value()).

    public PlataformaBaseException(final MsgErrorEnum msg) {
        super(msg.getMessage());
        this.httpCode = msg.getHttpStatus().value(); // ← aquí se fija 500/400 desde el enum
        this.internalCode = msg.getCode();
    }

    public PlataformaBaseException(final MsgErrorEnum msg, final Throwable cause) {
        super(msg.getMessage(), cause);
        this.httpCode = msg.getHttpStatus().value(); // ← aquí se fija 500/400 desde el enum
        this.internalCode = msg.getCode();
    }

    // ====== Overrides opcionales: forzar httpCode distinto al del enum ======

    public PlataformaBaseException(final MsgErrorEnum msg, final int httpCode) {
        super(msg.getMessage());
        this.httpCode = httpCode;                 // ← override manual (si lo necesitas)
        this.internalCode = msg.getCode();
    }

    public PlataformaBaseException(final MsgErrorEnum msg, final int httpCode, final Throwable cause) {
        super(msg.getMessage(), cause);
        this.httpCode = httpCode;                 // ← override manual (si lo necesitas)
        this.internalCode = msg.getCode();
    }

    public int getHttpCode() { return httpCode; }
    public String getInternalCode() { return internalCode; }
}
