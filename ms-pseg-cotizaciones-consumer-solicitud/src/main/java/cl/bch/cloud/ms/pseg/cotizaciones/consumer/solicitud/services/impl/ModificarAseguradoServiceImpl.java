// src/main/java/com/plataformasemi/cotizaciones/service/impl/ModificarAseguradoServiceImpl.java
package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarAseguradoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarAseguradoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarAseguradoService;

/**
 * ServiceImpl con validaciones y normalización de respuesta (norma).
 */
@Service
public class ModificarAseguradoServiceImpl implements ModificarAseguradoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarAseguradoServiceImpl.class);
    private final ModificarAseguradoRepository repository;

    public ModificarAseguradoServiceImpl(final ModificarAseguradoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ModificarAseguradoResponseDto modificar(final ModificarAseguradoRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        // Validaciones mínimas (presencia). El resto de campos se envían tal cual (pueden ser null).
        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (isBlank(req.getP_rut_asegurado())) throw new IllegalArgumentException("p_rut_asegurado requerido");
        if (isBlank(req.getP_usuario_modificacion())) throw new IllegalArgumentException("p_usuario_modificacion requerido");

        if (LOGGER.isInfoEnabled()) LOGGER.info("Modificando asegurado");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("ModificarAsegurado p_id_solicitud={}, p_rut_asegurado={}, p_usuario_modificacion={}",
                    maskId(req.getP_id_solicitud()),
                    maskText(req.getP_rut_asegurado()),
                    maskText(req.getP_usuario_modificacion()));
        }

        final ModificarAseguradoResponseDto r = repository.ejecutar(
                req.getP_id_solicitud(),
                req.getP_rut_asegurado(),
                req.getP_nombre_razon_social_asegurado(),
                req.getP_mail_asegurado(),
                req.getP_telefono_asegurado(),
                req.getP_region_asegurado(),
                req.getP_ciudad_asegurado(),
                req.getP_comuna_asegurado(),
                req.getP_direccion_asegurado(),
                req.getP_numero_dir_asegurado(),
                req.getP_departamento_block_asegurado(),
                req.getP_casa_asegurado(),
                req.getP_usuario_modificacion()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP (pcseSPModificaAsegurado)",
                    null, 500, "SP_MODIFICA_ASEGURADO_SIN_RESP");
        }

  

        return r;
    }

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
