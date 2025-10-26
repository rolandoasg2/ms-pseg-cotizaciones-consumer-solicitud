package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ConsultaDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ConsultaDocumentosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ConsultaDocumentosService;

/**
 * ServiceImpl con validaciones y normalización de respuesta.
 *
 * Nota: si tu interfaz ConsultaDocumentosService aún no declara "throws PlataformaBaseException, IllegalArgumentException",
 * agrega esas excepciones allí para mantener la misma firma que el ejemplo de ListaProductos.
 */
@Service
public class ConsultaDocumentosServiceImpl implements ConsultaDocumentosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsultaDocumentosServiceImpl.class);

    private final ConsultaDocumentosRepository repository;

    public ConsultaDocumentosServiceImpl(final ConsultaDocumentosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ConsultaDocumentosResponseDto consultar(final ConsultaDocumentosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Consultando documentos adjuntos por solicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("consultaDocumentos p_id_solicitud={}", maskId(req.getP_id_solicitud()));
        }

        final ConsultaDocumentosResponseDto r = repository.consultar(req.getP_id_solicitud());
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_CONSULTA_DOCUMENTOS_SIN_RESP");
        }



        return r;
    }

    

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
