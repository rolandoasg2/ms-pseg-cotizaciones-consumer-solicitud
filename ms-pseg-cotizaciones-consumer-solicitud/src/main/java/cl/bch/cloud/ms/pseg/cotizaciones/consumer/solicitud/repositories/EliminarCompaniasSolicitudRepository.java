package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarCompaniasSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Contrato de acceso a datos para el SP {@code pcseSPEliminarCompaniasSolicitud}.
 *
 * <p>Encapsula la ejecución del procedimiento almacenado y retorna
 * una respuesta normalizada (código/mensaje + vcEstado/vcEstadoCreacion).</p>
 */
public interface EliminarCompaniasSolicitudRepository {

    /**
     * Invoca el SP para eliminar una compañía asociada a una solicitud.
     *
     * @param idSolicitud       Identificador de la solicitud (mapea a p_id_solicitud)
     * @param idCompaniaSeguro  Identificador de la compañía (mapea a p_id_compania_seguro)
     * @param idUsuario         Identificador del usuario (mapea a p_id_usuario)
     * @param tipoUsuario       Tipo de usuario (mapea a p_tipo_usuario)
     * @return                  Respuesta normalizada
     * @throws PlataformaBaseException si falla la invocación al SP
     */
    EliminarCompaniasSolicitudResponseDto eliminar(
            Long idSolicitud,
            Long idCompaniaSeguro,
            String idUsuario,
            String tipoUsuario
    ) throws PlataformaBaseException;
}
