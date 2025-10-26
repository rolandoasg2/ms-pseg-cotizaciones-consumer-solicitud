package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.StoredProcedureQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ObtieneTipoUsuarioResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.enums.MsgErrorEnum;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ObtieneTipoUsuarioRepository;

@Repository
public class ObtieneTipoUsuarioRepositoryImpl implements ObtieneTipoUsuarioRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ObtieneTipoUsuarioRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPObtieneTipoUsuario";
    // IN
    private static final String P_ID_PERFIL = "p_id_perfil";
    // OUT
    private static final String P_TIPO_USUARIO = "p_tipo_usuario";
    private static final String VC_ESTADO = "vcEstado";
    private static final String VC_ESTADO_CREACION = "vcEstadoCreacion";

    private static final String OK = "OK";
    private static final String ERR_SP = "ERROR EN SP";

    @PersistenceContext
    private EntityManager em;

    /** Constructor público requerido por proxies/CGLIB y reglas de estilo. */
    public ObtieneTipoUsuarioRepositoryImpl() {
        // Intencional
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    public ObtieneTipoUsuarioResponseDto obtener(final String idPerfil) throws PlataformaBaseException {

        try {
            LOGGER.info("Invocando {}", SP_NAME);
            LOGGER.debug("{} {}={}", SP_NAME, P_ID_PERFIL, maskStr(idPerfil));

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    .registerStoredProcedureParameter(P_ID_PERFIL, String.class, ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO, String.class, ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION, String.class, ParameterMode.OUT);

            sp.setParameter(P_ID_PERFIL, idPerfil);
            sp.execute();

            final String tipoUsuario = (String) sp.getOutputParameterValue(P_TIPO_USUARIO);
            final String vcEstado = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            final ObtieneTipoUsuarioResponseDto resp = new ObtieneTipoUsuarioResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);
            resp.setTipoUsuario(tipoUsuario);

            if (OK.equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje(OK);
            } else {
                LOGGER.warn("SP retornó error: vcEstado={}, vcEstadoCreacion={}", vcEstado, safeMsg(vcDetalle));
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : ERR_SP);
            }
            return resp;

        
    } catch (PersistenceException ex) {
        LOGGER.error("Error de persistencia al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
        throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_OBTIENE_TIPO_USUARIO_ERR, ex);
    } catch (Exception ex) {
        LOGGER.error("Error inesperado al invocar SP {}. Causa: {}", SP_NAME, safeMsg(ex.getMessage()), ex);
        throw new PlataformaBaseException(MsgErrorEnum.MSG_ERROR_SP_OBTIENE_TIPO_USUARIO_ERR, ex);
    }

        
    }

    private static String maskStr(final String s) {
        if (s == null) return null;
        final String t = s.trim();
        return t.length() <= 4 ? "***" : ("***" + t.substring(t.length() - 4));
    }

    private static String safeMsg(final String m) {
        if (m == null) return "N/A";
        final String t = m.replaceAll("[\r\n\t]", " ").trim();
        return t.length() > 300 ? t.substring(0, 300) + "…" : t;
    }
}
