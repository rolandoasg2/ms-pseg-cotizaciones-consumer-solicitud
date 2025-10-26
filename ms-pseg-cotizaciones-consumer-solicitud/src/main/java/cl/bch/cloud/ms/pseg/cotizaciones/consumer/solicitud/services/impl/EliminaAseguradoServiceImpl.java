// src/main/java/com/plataformasemi/cotizaciones/service/impl/EliminaAseguradoServiceImpl.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminaAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminaAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminaAseguradoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminaAseguradoService;

/** ServiceImpl liviano: valida, loguea y delega en el Repository (que ya normaliza). */
@Service
public class EliminaAseguradoServiceImpl implements EliminaAseguradoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminaAseguradoServiceImpl.class);
    private final EliminaAseguradoRepository repository;

    public EliminaAseguradoServiceImpl(final EliminaAseguradoRepository repository) {
        this.repository = repository;
    }

    @Override
    public EliminaAseguradoResponseDto eliminar(final EliminaAseguradoRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        // Validaciones mínimas
        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_rut_asegurado())) throw new IllegalArgumentException("p_rut_asegurado requerido");

        final Long   idSolicitud = req.getP_id_solicitud();
        final String rut         = req.getP_rut_asegurado().trim();

        if (LOGGER.isInfoEnabled()) LOGGER.info("Eliminando asegurado");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("EliminaAsegurado p_id_solicitud={}, p_rut_asegurado={}",
                    maskId(idSolicitud), maskText(rut));
        }

        // Delegar en repo (normaliza codigo/mensaje)
        final EliminaAseguradoResponseDto r = repository.eliminar(idSolicitud, rut);
        if (r == null) {
            throw new PlataformaBaseException(
                    "Sin respuesta del SP (pcseSPEliminaAsegurado)", null, 500, "SP_ELIMINA_ASEGURADO_SIN_RESP");
        }


        return r;
    }

    // Helpers
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
    private static String maskId(Long id) {
        if (id == null) return "null";
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return "null";
        return (v.length() <= 3) ? "***" : (v.substring(0, 1) + "***");
    }
}
