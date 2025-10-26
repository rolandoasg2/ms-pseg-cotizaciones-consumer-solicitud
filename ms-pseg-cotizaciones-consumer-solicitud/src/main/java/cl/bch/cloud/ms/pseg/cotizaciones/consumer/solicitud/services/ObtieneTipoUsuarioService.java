package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;

/** Servicio para pcseSPObtieneTipoUsuario. */
public interface ObtieneTipoUsuarioService {
    ObtieneTipoUsuarioResponseDto obtener(ObtieneTipoUsuarioRequestDto req) throws PlataformaBaseException;
}
