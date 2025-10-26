package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarDocumentoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar pcseSPIngresarDocumentos.
 * Devuelve el ResponseDto ya normalizado (codigo/mensaje) y con p_corr_documento.
 */
public interface IngresarDocumentoRepository {

    IngresarDocumentoResponseDto ingresar(
            Long p_id_solicitud,
            String p_id_documento_adjunto,
            String p_documento_principal,
            String p_ruta_documento_origen,
            String p_ruta_documento_destino,
            String p_fecha_creacion,   // ISO string; el repo lo convierte a java.util.Date
            String p_usuario_creacion
    ) throws PlataformaBaseException;
}
