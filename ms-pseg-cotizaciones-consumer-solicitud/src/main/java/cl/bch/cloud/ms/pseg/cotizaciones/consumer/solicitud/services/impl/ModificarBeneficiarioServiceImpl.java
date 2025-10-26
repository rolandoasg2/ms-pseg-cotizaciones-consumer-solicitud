package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarBeneficiarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarBeneficiarioRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarBeneficiarioService;

@Service
public class ModificarBeneficiarioServiceImpl implements ModificarBeneficiarioService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarBeneficiarioServiceImpl.class);
    private final ModificarBeneficiarioRepository repository;

    public ModificarBeneficiarioServiceImpl(ModificarBeneficiarioRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public ModificarBeneficiarioResponseDto modificar(ModificarBeneficiarioRequestDto req) {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Service modificar beneficiario (p_id_solicitud={}, p_rut_beneficiario={}, p_usuario_modificacion={})",
                    maskId(req.getP_id_solicitud()), maskRut(req.getP_rut_beneficiario()), maskText(req.getP_usuario_modificacion()));
        }

        ModificarBeneficiarioResponseDto r;
        try {
            r = repository.ejecutar(
                // nueva firma del SP / repository (SIN p_id_ejecutivo_banco, CON p_usuario_modificacion al final)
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
                req.getP_usuario_modificacion()
            );
        } catch (Exception ex) {
            if (LOGGER.isErrorEnabled()) {
                LOGGER.error("Error en modificar beneficiario: {}", safeMsg(ex.getMessage()), ex);
            }
            r = new ModificarBeneficiarioResponseDto();
            r.setCodigo(500);
            r.setMensaje("ERROR");
            r.setVcEstado("ERROR");
            r.setVcEstadoCreacion("Excepción en servicio: " + safeMsg(ex.getMessage()));
            return r;
        }

        // Normalización final (mismo estilo previamente usado)
        if (r != null) {
            if (r.getCodigo() <= 0) {
                if ("OK".equalsIgnoreCase(r.getVcEstado())) {
                    r.setCodigo(200);
                    if (isBlank(r.getMensaje())) r.setMensaje("OK");
                } else {
                    r.setCodigo(400);
                    if (isBlank(r.getMensaje())) {
                        r.setMensaje(!isBlank(r.getVcEstadoCreacion()) ? r.getVcEstadoCreacion() : "ERROR EN SP");
                    }
                }
            } else if (isBlank(r.getMensaje())) {
                r.setMensaje("OK".equalsIgnoreCase(r.getVcEstado())
                        ? "OK"
                        : (!isBlank(r.getVcEstadoCreacion()) ? r.getVcEstadoCreacion() : "ERROR EN SP"));
            }
        } else {
            r = new ModificarBeneficiarioResponseDto();
            r.setCodigo(500);
            r.setMensaje("SIN RESPUESTA DEL REPOSITORIO");
            r.setVcEstado("ERROR");
            r.setVcEstadoCreacion("No se obtuvo respuesta del SP");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Modificar beneficiario → codigo={}, estado={}", r.getCodigo(), r.getVcEstado());
        }
        return r;
    }

    // ==========================
    // Utilidades locales
    // ==========================
    private static boolean isBlank(String v) {
        return v == null || v.trim().isEmpty();
    }

    private static String maskId(Long id) {
        if (id == null) return "null";
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    private static String maskRut(String rut) {
        if (rut == null || rut.isEmpty()) return "null";
        String s = rut.trim();
        if (s.length() <= 3) return "***";
        return s.substring(0, 2) + "***" + s.substring(s.length() - 1);
    }

    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return "null";
        return (v.length() <= 3) ? "***" : (v.substring(0, 1) + "***");
    }

    private static String safeMsg(String m) {
        if (m == null) return "N/A";
        String t = m.replaceAll("[\\r\\n\\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
