package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaItemDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresarMateriaAseguradaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresarMateriaAseguradaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresarMateriaAseguradaService;

import java.util.List;

/**
 * ServiceImpl con validaciones y normalización estándar.
 */
@Service
public class IngresarMateriaAseguradaServiceImpl implements IngresarMateriaAseguradaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarMateriaAseguradaServiceImpl.class);

    private final IngresarMateriaAseguradaRepository repository;

    public IngresarMateriaAseguradaServiceImpl(final IngresarMateriaAseguradaRepository repository) {
        this.repository = repository;
    }

    @Override
    public IngresarMateriaAseguradaResponseDto ingresar(final IngresarMateriaAseguradaRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_id_rubro() == null) throw new IllegalArgumentException("p_id_rubro requerido");
        if (req.getP_id_tipo_seguro() == null) throw new IllegalArgumentException("p_id_tipo_seguro requerido");

        final List<IngresarMateriaAseguradaItemDto> items = req.getItems();
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("items requerido (no vacío)");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Ingresando materia asegurada");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("ingresarMateriaAsegurada p_id_solicitud={} p_id_rubro={} p_id_tipo_seguro={}",
                    maskId(req.getP_id_solicitud()), maskId(req.getP_id_rubro()), maskId(req.getP_id_tipo_seguro()));
        }

        final IngresarMateriaAseguradaResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(),
                req.getP_id_rubro(),
                req.getP_id_tipo_seguro(),
                items
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_INGRESAR_MATERIA_ASEGURADA_SIN_RESP");
        }

        // Nota: el repo ya normaliza (200/OK vs 400/ERROR) según vcEstado.
        return r;
    }

    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
