package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ModificarDocumentosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ModificarDocumentosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ModificarDocumentosService;

/**
 * ServiceImpl con validaciones, normalización de p_documento_principal y
 * normalización de la respuesta (código y mensaje) sin pisar el repo.
 */
@Service
public class ModificarDocumentosServiceImpl implements ModificarDocumentosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ModificarDocumentosServiceImpl.class);

    private final ModificarDocumentosRepository repository;

    public ModificarDocumentosServiceImpl(final ModificarDocumentosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ModificarDocumentosResponseDto modificar(final ModificarDocumentosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        // ===== Validaciones mínimas =====
        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");
        if (req.getP_corr_documento() == null) throw new IllegalArgumentException("p_corr_documento requerido");
        if (isBlank(req.getP_id_documento_adjunto())) throw new IllegalArgumentException("p_id_documento_adjunto requerido");
        if (isBlank(req.getP_documento_principal())) throw new IllegalArgumentException("p_documento_principal requerido");
        if (req.getP_fecha_modificacion() == null) throw new IllegalArgumentException("p_fecha_modificacion requerido");
        if (isBlank(req.getP_usuario_modificacion())) throw new IllegalArgumentException("p_usuario_modificacion requerido");

        // ===== Normalización p_documento_principal (CHAR(1) en tabla) =====
        String docPrin = req.getP_documento_principal();
        docPrin = (docPrin == null) ? null : docPrin.trim();
        if (isBlank(docPrin)) throw new IllegalArgumentException("p_documento_principal requerido");
        //docPrin = docPrin.substring(0, 1).toUpperCase(); // "C" o "D" típicamente

        // ===== Logging =====
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Modificando documento adjunto");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("ModificarDocumentos p_id_solicitud={}, p_corr_documento={}, p_id_documento_adjunto={}, p_documento_principal={}",
                    maskId(req.getP_id_solicitud()),
                    maskId(req.getP_corr_documento()),
                    maskText(req.getP_id_documento_adjunto()),
                    maskText(docPrin));
        }

        // ===== Invocar repositorio =====
        final ModificarDocumentosResponseDto r = repository.modificar(
                req.getP_id_solicitud(),
                req.getP_corr_documento(),
                req.getP_id_documento_adjunto(),
                docPrin, // <- normalizado a 1 char upper
                req.getP_ruta_documento_origen(),
                req.getP_ruta_documento_destino(),
                req.getP_fecha_modificacion(),
                req.getP_usuario_modificacion()
        );

        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_MODIFICAR_DOCUMENTOS_SIN_RESP");
        }

        // ===== Normalización de salida (sin pisar repo si ya trajo código) =====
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

        return r;
    }

    // ===== Helpers =====
    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(Long id) {
        if (id == null) return null;
        String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }

    /** Enmascara texto para logs (evita exponer datos sensibles). */
    private static String maskText(String v) {
        if (v == null || v.isEmpty()) return null;
        return (v.length() <= 3) ? "***" : (v.substring(0, 1) + "***");
    }
}
