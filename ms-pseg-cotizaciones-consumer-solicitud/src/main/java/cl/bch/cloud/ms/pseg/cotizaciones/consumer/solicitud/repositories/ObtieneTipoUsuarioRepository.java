package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/** Repositorio para pcseSPObtieneTipoUsuario. */
public interface ObtieneTipoUsuarioRepository {
    ObtieneTipoUsuarioResponseDto obtener(String idPerfil) throws PlataformaBaseException;
}
