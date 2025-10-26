package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Catálogo de mensajes/códigos.
 * El 500/400 “viven” en httpStatus (p.ej. INTERNAL_SERVER_ERROR → 500).
 * Para evitar confusiones, code = nombre de la constante.
 */
@Getter
public enum MsgErrorEnum {

    // Genéricos
    GENERIC_ERROR(
        "MSG_ERROR_GENERIC",
        "Error interno del servidor.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    INVALID_INPUT(
        "MSG_ERROR_INVALID_INPUT",
        "Error solicitud invalida.",
        HttpStatus.BAD_REQUEST // 400
    ),

    // SP / Repos
    MSG_ERROR_SP_LISTA_PRODUCTOS_ERR(
        "MSG_ERROR_SP_LISTA_PRODUCTOS_ERR",
        "No fue posible obtener la lista de productos sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    MSG_ERROR_SP_LISTAR_RUBROS_ERR(
        "MSG_ERROR_SP_LISTAR_RUBROS_ERR",
        "No fue posible obtener los rubros sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    MSG_ERROR_SP_CONSULTAR_PLANTILLA_ERR(
        "MSG_ERROR_SP_CONSULTAR_PLANTILLA_ERR",
        "No fue posible consultar la plantilla sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),    
 // NUEVO: usado en ObtenerMinimoCotizacionesRepositoryImpl
    MSG_ERROR_SP_OBTENER_MINIMO_COTIZACIONES_ERR(
        "MSG_ERROR_SP_OBTENER_MINIMO_COTIZACIONES_ERR",
        "No fue posible obtener el mínimo de cotizaciones sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ), 
 // NUEVO: usado en AprobarCotizacionRepositoryImpl
    MSG_ERROR_SP_APROBAR_COTIZACION_ERR(
        "MSG_ERROR_SP_APROBAR_COTIZACION_ERR",
        "No fue posible aprobar la cotización sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
 // En MsgErrorEnum
    MSG_ERROR_SP_ENVIAR_SOLICITUD_COMPANIAS_ERR(
        "MSG_ERROR_SP_ENVIAR_SOLICITUD_COMPANIAS_ERR",
        "No fue posible enviar la solicitud a las compañías sp.",
        HttpStatus.INTERNAL_SERVER_ERROR
    ),
    // En MsgErrorEnum
    MSG_ERROR_SP_LISTAR_ESTADOS_ERR(
        "MSG_ERROR_SP_LISTAR_ESTADOS_ERR",
        "No fue posible listar estados sp.",
        HttpStatus.INTERNAL_SERVER_ERROR
    ),
 // ===== NUEVOS: usados en ObtieneTipoUsuario =====
    MSG_ERROR_SP_OBTIENE_TIPO_USUARIO_ERR(
        "MSG_ERROR_SP_OBTIENE_TIPO_USUARIO_ERR",
        "No fue posible obtener el tipo de usuario desde el SP.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),   
 // NUEVO: usado en IngresoSolicitudRepositoryImpl
    MSG_ERROR_SP_INGRESAR_SOLICITUD_ERR(
        "MSG_ERROR_SP_INGRESAR_SOLICITUD_ERR",
        "No fue posible ingresar la solicitud sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en ListarGestionSolicitudesRepositoryImpl
    MSG_ERROR_SP_LISTAR_GESTION_SOL_ERR(
        "MSG_ERROR_SP_LISTAR_GESTION_SOL_ERR",
        "No fue posible listar gestion solicitud sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en ListarGestionSolicitudesRepositoryImpl
    MSG_ERROR_SP_LISTAR_GESTION_COT_ERR(
        "MSG_ERROR_SP_LISTAR_GESTION_COT_ERR",
        "No fue posible listar gestion solicitud gestion sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en ListarRubrosRepositoryImpl
    MSG_ERROR_SP_LISTA_RUBROS_ERR(
        "MSG_ERROR_SP_LISTA_RUBROS_ERR",
        "No fue posible listar rubros sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en DetalleSolicitudRepositoryImpl
    MSG_ERROR_SP_DETALLE_SOLICITUD_ERR(
        "MSG_ERROR_SP_DETALLE_SOLICITUD_ERR",
        "No fue posible detallar solicitud sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en ListarPadreHijoRepositoryImpl
    MSG_ERROR_SP_LISTAR_PADRE_HIJO_ERR(
        "MSG_ERROR_SP_LISTAR_PADRE_HIJO_ERR",
        "No fue posible listar padre hijo sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en ConsultarMateriaAseguradaRepositoryImpl
    MSG_ERROR_SP_CONSULTAR_MATERIA_ASEGURADA_ERR(
        "MSG_ERROR_SP_CONSULTAR_MATERIA_ASEGURADA_ERR",
        "No fue posible consultar materia asegurada sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en ListarPadreRepositoryImpl
    MSG_ERROR_SP_LISTA_PADRE_ERR(
        "MSG_ERROR_SP_LISTA_PADRE_ERR",
        "No fue posible listrar padre sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en AgregarCompaniasSolicitudRepositoryImpl
    SP_AGREGAR_COMPANIAS_SOLICITUD_ERR(
        "SP_AGREGAR_COMPANIAS_SOLICITUD_ERR",
        "No fue posible agregar companias solicitud sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    ),
    // NUEVO: usado en IngresarAseguradoRepositoryImpl
    MSG_ERROR_SP_INGRESAR_ASEGURADO_ERR(
        "MSG_ERROR_SP_INGRESAR_ASEGURADO_ERR",
        "No fue posible ingresar el asegurado sp.",
        HttpStatus.INTERNAL_SERVER_ERROR // 500
    );

    private final String code;          // coincide con el nombre de la constante
    private final String message;       // mensaje funcional (no expone nombre del SP)
    private final HttpStatus httpStatus;

    MsgErrorEnum(String code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public int getHttpCode() {
        return httpStatus.value();
    }
}
