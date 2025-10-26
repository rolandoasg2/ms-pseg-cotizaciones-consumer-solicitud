package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.DevolverSolicitudResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.DevolverSolicitudRepository;

/**
 * RepositoryImpl: invoca pcseSPDevolverSolicitud
 * IN : p_id_solicitud, p_id_usuario, p_tipo_usuario, p_observacion
 * OUT: vcEstado, vcEstadoCreacion
 * La normalización (codigo/mensaje) se realiza aquí.
 */
@Repository
public class DevolverSolicitudRepositoryImpl implements DevolverSolicitudRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(DevolverSolicitudRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPDevolverSolicitud";

    // IN
    private static final String P_ID_SOLICITUD = "p_id_solicitud";
    private static final String P_ID_USUARIO   = "p_id_usuario";
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";
    private static final String P_OBSERVACION  = "p_observacion";

    // OUT
    private static final String VC_ESTADO       = "vcEstado";
    private static final String VC_ESTADO_CREA  = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW) // cambia estado → transacción nueva
    public DevolverSolicitudResponseDto devolver(final DevolverSolicitudRequestDto req) throws PlataformaBaseException {
        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} {}={}, {}=***, {}={}, {}=len({})",
                        SP_NAME,
                        P_ID_SOLICITUD, maskId(req.getP_id_solicitud()),
                        P_ID_USUARIO,
                        P_TIPO_USUARIO, req.getP_tipo_usuario(),
                        P_OBSERVACION, safeLen(req.getP_observacion()));
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_SOLICITUD, Long.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO,   String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_OBSERVACION,  String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(VC_ESTADO,      String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREA, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_SOLICITUD, req.getP_id_solicitud());
            sp.setParameter(P_ID_USUARIO,   req.getP_id_usuario());
            sp.setParameter(P_TIPO_USUARIO, req.getP_tipo_usuario());
            sp.setParameter(P_OBSERVACION,  req.getP_observacion());

            sp.execute();

            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREA);

            final DevolverSolicitudResponseDto resp = new DevolverSolicitudResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            // Normalización de respuesta
            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.warn("Error al invocar SP {}. Causa: {}", SP_NAME, ex.getMessage());
            throw new PlataformaBaseException("Error al invocar SP " + SP_NAME, ex, 500, "SP_DEVOLVER_SOLICITUD_ERR");
        }
    }

    private static String maskId(Long id) {
        if (id == null) return null;
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
        }
    private static int safeLen(String s) { return s == null ? 0 : s.length(); }
}
