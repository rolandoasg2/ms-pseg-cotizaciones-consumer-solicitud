package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarAseguradosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresarAseguradoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresarAseguradoService;

/**
 * =============================================================================
 * ServiceImpl : IngresarAseguradoServiceImpl
 * Responsabilidad:
 *   - Logging INFO/DEBUG con máscara.
 *   - Delegación al repository.
 *   - Normalización {codigo, mensaje} provista por el repository.
 * =============================================================================
 */
@Service
public class IngresarAseguradoServiceImpl implements IngresarAseguradoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarAseguradoServiceImpl.class);

    private final IngresarAseguradoRepository repository;

    public IngresarAseguradoServiceImpl(final IngresarAseguradoRepository repository) {
        this.repository = repository;
    }

    @Override
    public IngresarAseguradosResponseDto ingresar(final IngresarAseguradoRequestDto req) {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Ingresando asegurado a la solicitud");
        }
        if (LOGGER.isDebugEnabled() && req != null) {
            LOGGER.debug("ingresarAsegurado p_id_solicitud={} p_rut_asegurado={} p_usuario_creacion={}",
                    maskId(req.getIdSolicitud()), maskRut(req.getRutAsegurado()), safe(req.getUsuarioCreacion()));
        }

        final IngresarAseguradosResponseDto response = repository.ejecutar(
                req.getIdSolicitud(),
                req.getRutAsegurado(),
                req.getNombreRazonSocialAsegurado(),
                req.getMailAsegurado(),
                req.getTelefonoAsegurado(),
                req.getRegionAsegurado(),
                req.getCiudadAsegurado(),
                req.getComunaAsegurado(),
                req.getDireccionAsegurado(),
                req.getNumeroDirAsegurado(),
                req.getDepartamentoBlockAsegurado(),
                req.getCasaAsegurado(),
                req.getUsuarioCreacion()
        );

        if (response == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_INGRESAR_ASEGURADO_SIN_RESP");
        }

        return response;
    }

    // ===================== Utils (mask/safe) =====================
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String maskRut(final String rut) {
        if (rut == null) return null;
        final String s = rut.trim();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String safe(final String v) {
        if (v == null) return null;
        return v.replaceAll("[\\r\\n]+", " ");
    }
}
