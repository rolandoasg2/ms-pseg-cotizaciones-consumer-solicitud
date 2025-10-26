package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresaBeneficiariosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.IngresaBeneficiariosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.IngresaBeneficiariosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.IngresaBeneficiariosService;

/**
 * ServiceImpl con validaciones y normalización mínima del flujo.
 *
 * Nota: Asegura que la interfaz IngresaBeneficiariosService declare:
 *   IngresaBeneficiariosResponseDto ingresar(IngresaBeneficiariosRequestDto req)
 *       throws PlataformaBaseException, IllegalArgumentException;
 */
@Service
public class IngresaBeneficiariosServiceImpl implements IngresaBeneficiariosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresaBeneficiariosServiceImpl.class);

    private final IngresaBeneficiariosRepository repository;

    public IngresaBeneficiariosServiceImpl(final IngresaBeneficiariosRepository repository) {
        this.repository = repository;
    }

    @Override
    public IngresaBeneficiariosResponseDto ingresar(final IngresaBeneficiariosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_rut_beneficiario())) throw new IllegalArgumentException("p_rut_beneficiario requerido");
        if (isBlank(req.getP_nombre_razon_social_beneficiario()))
            throw new IllegalArgumentException("p_nombre_razon_social_beneficiario requerido");
        if (isBlank(req.getP_usuario_creacion()))
            throw new IllegalArgumentException("p_usuario_creacion requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Ingresando beneficiario en solicitud");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("ingresaBeneficiario p_id_solicitud={}", maskId(req.getP_id_solicitud()));
        }

        final IngresaBeneficiariosResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(),
                req.getP_rut_beneficiario(),
                req.getP_nombre_razon_social_beneficiario(),
                req.getP_mail_beneficiario(),
                req.getP_telefono_beneficiario(),
                req.getP_region_beneficiario(),
                req.getP_ciudad_beneficiario(),
                req.getP_comuna_beneficiario(),
                req.getP_direccion_beneficiario(),
                req.getP_numero_dir_beneficiario(),
                req.getP_departamento_block_beneficiario(),
                req.getP_casa_beneficiario(),
                req.getP_usuario_creacion()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_INGRESA_BENEFICIARIO_SIN_RESP");
        }

        return r;
    }

    // Utils
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
