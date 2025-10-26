package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.EliminarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.EliminarBeneficiarioRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.EliminarBeneficiarioService;

/**
 * ServiceImpl con validaciones y manejo de respuesta nula del repositorio.
 *
 * Nota: asegúrate que la interfaz EliminarBeneficiarioService declare:
 *   EliminarBeneficiarioResponseDto eliminar(EliminarBeneficiarioRequestDto req)
 *       throws PlataformaBaseException, IllegalArgumentException;
 */
@Service
public class EliminarBeneficiarioServiceImpl implements EliminarBeneficiarioService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EliminarBeneficiarioServiceImpl.class);

    private final EliminarBeneficiarioRepository repository;

    public EliminarBeneficiarioServiceImpl(final EliminarBeneficiarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public EliminarBeneficiarioResponseDto eliminar(final EliminarBeneficiarioRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_rut_beneficiario())) throw new IllegalArgumentException("p_rut_beneficiario requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Eliminando beneficiario desde solicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("eliminarBeneficiario p_id_solicitud={}, p_rut_beneficiario={}",
                    maskId(req.getP_id_solicitud()), maskRut(req.getP_rut_beneficiario()));
        }

        final EliminarBeneficiarioResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(),
                req.getP_rut_beneficiario()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_ELIMINA_BENEFICIARIO_SIN_RESP");
        }

        return r;
    }

    // ==== Utils ====
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    /** Enmascara RUT dejando primeros 2 y dígito verificador. */
    private static String maskRut(String rut) {
        if (rut == null || rut.isEmpty()) return null;
        String s = rut.trim();
        return s.length() <= 3 ? "***" : (s.substring(0, 2) + "***" + s.substring(s.length() - 1));
    }
}
