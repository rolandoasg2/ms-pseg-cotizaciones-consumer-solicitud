package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarPlantillaMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ConsultarPlantillaMateriaAseguradaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ConsultarPlantillaMateriaAseguradaService;

/**
 * ServiceImpl: valida entrada y delega al Repository.
 */
@Service
public class ConsultarPlantillaMateriaAseguradaServiceImpl implements ConsultarPlantillaMateriaAseguradaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultarPlantillaMateriaAseguradaServiceImpl.class);

    private final ConsultarPlantillaMateriaAseguradaRepository repository;

    public ConsultarPlantillaMateriaAseguradaServiceImpl(final ConsultarPlantillaMateriaAseguradaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ConsultarPlantillaMateriaAseguradaResponseDto consultar(final ConsultarPlantillaMateriaAseguradaRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getIdRubro() == null) {
            throw new IllegalArgumentException("p_id_rubro requerido");
        }
        if (req.getIdTipoSeguro() == null) {
            throw new IllegalArgumentException("p_id_tipo_seguro requerido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Consultando plantilla de materia asegurada");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("consultarPlantillaMateriaAsegurada p_id_rubro={}, p_id_tipo_seguro={}",
                    maskId(req.getIdRubro()), maskId(req.getIdTipoSeguro()));
        }

        final ConsultarPlantillaMateriaAseguradaResponseDto resp =
                repository.consultar(req.getIdRubro(), req.getIdTipoSeguro());

        if (resp == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_CONSULTA_PLANTILLA_SIN_RESP");
        }
        return resp;
    }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(final Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return (s.length() <= 4) ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
