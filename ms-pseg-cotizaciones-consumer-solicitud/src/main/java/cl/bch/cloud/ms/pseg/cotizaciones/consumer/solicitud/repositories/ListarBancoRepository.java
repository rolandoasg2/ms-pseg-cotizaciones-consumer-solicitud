package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBancoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/**
 * Repositorio para invocar el SP {@code pcseSPListaBancos}.
 */
public interface ListarBancoRepository {

    /**
     * Lista bancos vigentes.
     *
     * <p>No recibe parámetros de entrada (consistente con la firma del SP).</p>
     *
     * @return respuesta normalizada (código, mensaje, {@code p_cursor}, {@code vcEstado}, {@code vcEstadoCreacion})
     * @throws PlataformaBaseException error de integración o del SP
     */
    ListarBancoResponseDto listar() throws PlataformaBaseException;
}
