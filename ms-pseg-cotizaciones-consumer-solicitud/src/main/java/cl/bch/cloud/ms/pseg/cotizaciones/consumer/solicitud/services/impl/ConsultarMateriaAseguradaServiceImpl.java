package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ConsultarMateriaAseguradaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ConsultarMateriaAseguradaService;

import java.math.BigDecimal;

/**
 * ServiceImpl con validaciones y normalización de respuesta.
 *
 * Nota: si tu interfaz ConsultarMateriaAseguradaService aún no declara
 * "throws PlataformaBaseException, IllegalArgumentException",
 * agrégalas allí para mantener la misma firma que otros servicios.
 */
@Service
public class ConsultarMateriaAseguradaServiceImpl implements ConsultarMateriaAseguradaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultarMateriaAseguradaServiceImpl.class);

    private final ConsultarMateriaAseguradaRepository repository;

    public ConsultarMateriaAseguradaServiceImpl(final ConsultarMateriaAseguradaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ConsultarMateriaAseguradaResponseDto consultarMateriaAsegurada(final ConsultarMateriaAseguradaRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_id_rubro() == null) throw new IllegalArgumentException("p_id_rubro requerido");
        if (req.getP_id_tipo_seguro() == null) throw new IllegalArgumentException("p_id_tipo_seguro requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Consultando Materia Asegurada");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("consultarMateriaAsegurada p_id_solicitud={} p_id_rubro={} p_id_tipo_seguro={}",
                    maskId(req.getP_id_solicitud()),
                    maskId(req.getP_id_rubro()),
                    maskId(req.getP_id_tipo_seguro()));
        }

        final ConsultarMateriaAseguradaResponseDto r = repository.ejecutarSpConsultarMateriaAsegurada(req);
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_CONSULTAR_MATERIA_ASEGURADA_SIN_RESP");
        }

        return r;
    }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(BigDecimal n) {
        if (n == null) return null;
        final String s = n.toPlainString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
