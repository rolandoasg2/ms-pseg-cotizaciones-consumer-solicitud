package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarCompaniasTipoSeguroResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarCompaniasTipoSeguroRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarCompaniasTipoSeguroService;

/**
 * ServiceImpl con validaciones y delegación.
 */
@Service
public class ListarCompaniasTipoSeguroServiceImpl implements ListarCompaniasTipoSeguroService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarCompaniasTipoSeguroServiceImpl.class);

    private final ListarCompaniasTipoSeguroRepository repository;

    public ListarCompaniasTipoSeguroServiceImpl(final ListarCompaniasTipoSeguroRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarCompaniasTipoSeguroResponseDto listar(final ListarCompaniasTipoSeguroRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
       // if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_rubro() == null) throw new IllegalArgumentException("p_rubro requerido");
        if (req.getP_tipo_seguro() == null) throw new IllegalArgumentException("p_tipo_seguro requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando compañías por tipo de seguro");
        }

        final ListarCompaniasTipoSeguroResponseDto r = repository.listar(
                //req.getP_id_solicitud(),
                req.getP_rubro(),
                req.getP_tipo_seguro()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_COMP_TIPO_SEG_SIN_RESP");
        }
        return r;
    }
}
