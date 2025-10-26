package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions;

import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Handler de excepciones con compatibilidad "legacy" de transporte.
 * <p>
 * Política de transporte (legacy):
 * - PlataformaBaseException: HTTP 200 siempre; body.codigo = ex.getHttpCode() (incluye 500).
 * - Validación/entrada (Spring): HTTP 200; body.codigo = 400.
 * - Técnicos no controlados/infra: HTTP 500 real; body.codigo = 500.
 */
@ControllerAdvice(annotations = RestController.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
public final class GlobalExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private static final int CODE_BAD_REQUEST = HttpStatus.BAD_REQUEST.value(); // 400
    private static final int CODE_INTERNAL = HttpStatus.INTERNAL_SERVER_ERROR.value(); // 500

    private static final String MSG_INVALID = "Error solicitud inválida.";
    private static final String MSG_INTERNAL = "Error interno del servidor.";

    /**
     * Constructor público para cumplir con la regla AtLeastOneConstructor de PMD y permitir la creación del bean por Spring.
     */
    public GlobalExceptionHandler() {
        // Intencionalmente vacío
    }

    /**
     * Maneja excepciones de tipo PlataformaBaseException.
     * @param ex Excepción de negocio/técnica.
     * @return ResponseEntity con HTTP 200 y código de error en el body.
     */
    @ExceptionHandler(PlataformaBaseException.class)
    @ResponseBody
    public ResponseEntity<ApiErrorBody> onPlataforma(final PlataformaBaseException ex) {
        final int code = ex.getHttpCode();
        final String msg = ApiErrorBody.safeMsg(ex.getMessage());

        if (code >= CODE_INTERNAL) {
            LOGGER.error("PBEx[{}]: internalCode={}, msg={}", code, ex.getInternalCode(), msg, ex);
        } else {
            LOGGER.warn("PBEx[{}]: internalCode={}, msg={}", code, ex.getInternalCode(), msg);
        }

        return ResponseEntity.ok(new ApiErrorBody(code, msg));
    }

    /**
     * Maneja excepciones de validación o entrada inválida.
     * @param ex Excepción de validación (ej. JSON mal formateado, argumentos inválidos).
     * @return ResponseEntity con HTTP 200 y código 400 en el body.
     */
    @ExceptionHandler({
        MethodArgumentNotValidException.class,
        HttpMessageNotReadableException.class,
        BindException.class,
        MethodArgumentTypeMismatchException.class,
        ConstraintViolationException.class,
        HttpRequestMethodNotSupportedException.class,
        HttpMediaTypeNotSupportedException.class
    })
    @ResponseBody
    public ResponseEntity<ApiErrorBody> onInvalidInput(final Exception ex) {
        final String msg = ApiErrorBody.safeMsg(ex.getMessage());
        LOGGER.warn("Entrada inválida (legacy 200): type={}, msg={}", ex.getClass().getSimpleName(), msg);
        return ResponseEntity.ok(new ApiErrorBody(CODE_BAD_REQUEST, MSG_INVALID));
    }

    /**
     * Maneja excepciones de acceso a datos.
     * @param ex Excepción de acceso a datos.
     * @return ResponseEntity con HTTP 500 y código 500 en el body.
     */
    @ExceptionHandler(DataAccessException.class)
    @ResponseBody
    public ResponseEntity<ApiErrorBody> onDataAccess(final DataAccessException ex) {
        final String msg = ApiErrorBody.safeMsg(ex.getMessage());
        LOGGER.error("DataAccessException: msg={}", msg, ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                             .body(new ApiErrorBody(CODE_INTERNAL, MSG_INTERNAL));
    }

    /**
     * Maneja excepciones genéricas no controladas.
     * @param ex Excepción genérica.
     * @return ResponseEntity con HTTP 500 y código 500 en el body.
     */
    @ExceptionHandler({ Exception.class, RuntimeException.class })
    @ResponseBody
    public ResponseEntity<ApiErrorBody> onAny(final Exception ex) {
        final String msg = ApiErrorBody.safeMsg(ex.getMessage());
        LOGGER.error("Unhandled exception: type={}, msg={}", ex.getClass().getSimpleName(), msg, ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                             .body(new ApiErrorBody(CODE_INTERNAL, MSG_INTERNAL));
    }
}