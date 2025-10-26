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

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.RegistrarRespuestaCompaniaRepository;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Repository
public class RegistrarRespuestaCompaniaRepositoryImpl implements RegistrarRespuestaCompaniaRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegistrarRespuestaCompaniaRepositoryImpl.class);

    private static final String SP_NAME = "pcseSPRegistrarRespuestaCompania";

    // Parámetros IN
    private static final String P_ID_SOLICITUD               = "p_id_solicitud";
    private static final String P_ID_COMPANIA_SEGURO         = "p_id_compania_seguro";
    private static final String P_ID_MONEDA                  = "p_id_moneda";
    private static final String P_VALOR_PRIMA_NETA           = "p_valor_prima_neta";
    private static final String P_VALOR_PRIMA_AFECTA         = "p_valor_prima_afecta";
    private static final String P_VALOR_PRIMA_BRUTA          = "p_valor_prima_bruta";
    private static final String P_ID_MEDIO_DE_PAGO           = "p_id_medio_de_pago";
    private static final String P_ID_BANCO                   = "p_id_banco";
    private static final String P_ID_TIPO_CUENTA             = "p_id_tipo_cuenta";
    private static final String P_NRO_CUENTA                 = "p_nro_cuenta";
    private static final String P_CANTIDAD_CUOTAS            = "p_cantidad_cuotas";
    private static final String P_FECHA_INICIO_VIGENCIA      = "p_fecha_inicio_vigencia";
    private static final String P_FECHA_TERMINO_VIGENCIA     = "p_fecha_termino_vigencia";
    private static final String P_DIA_VENC_PRIMERA_CUOTA     = "p_dia_vencimiento_primera_cuota";
    private static final String P_ID_COTIZACION_COMPANIA     = "p_id_cotizacion_compania";
    private static final String P_RUTA_COTIZACION_COMPANIA   = "p_ruta_cotizacion_compania";
    private static final String P_ID_COTIZACION_PROPUESTA    = "p_id_cotizacion_propuesta";
    private static final String P_RUTA_COTIZACION_PROPUESTA  = "p_ruta_cotizacion_propuesta";
    private static final String P_ID_USUARIO                 = "p_id_usuario";
    private static final String P_TIPO_USUARIO               = "p_tipo_usuario";

    // Parámetros OUT
    private static final String VC_ESTADO                    = "vcEstado";
    private static final String VC_ESTADO_CREACION            = "vcEstadoCreacion";

    @PersistenceContext
    private EntityManager em;

    @Override
   // @Transactional(Transactional.TxType.REQUIRES_NEW)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public RegistrarRespuestaCompaniaResponseDto registrarRespuestaCompania(
            Long p_id_solicitud,
            Long p_id_compania_seguro,
            Long p_id_moneda,
            Long p_valor_prima_neta,
            Long p_valor_prima_afecta,
            Long p_valor_prima_bruta,
            Long p_id_medio_de_pago,
            Long p_id_banco,
            Long p_id_tipo_cuenta,
            String p_nro_cuenta,
            Long p_cantidad_cuotas,
            Date p_fecha_inicio_vigencia,
            Date p_fecha_termino_vigencia,
            Date p_dia_vencimiento_primera_cuota,
            String p_id_cotizacion_compania,
            String p_ruta_cotizacion_compania,
            String p_id_cotizacion_propuesta,
            String p_ruta_cotizacion_propuesta,
            String p_id_usuario,
            String p_tipo_usuario) {

        try {
            if (LOGGER.isInfoEnabled()) {
                LOGGER.info("Invocando {}", SP_NAME);
            }

            final StoredProcedureQuery sp = em.createStoredProcedureQuery(SP_NAME)
                    // IN
                    .registerStoredProcedureParameter(P_ID_SOLICITUD,              Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COMPANIA_SEGURO,        Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_MONEDA,                 Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_VALOR_PRIMA_NETA,          Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_VALOR_PRIMA_AFECTA,        Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_VALOR_PRIMA_BRUTA,         Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_MEDIO_DE_PAGO,          Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_BANCO,                  Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_TIPO_CUENTA,            Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_NRO_CUENTA,                String.class,  ParameterMode.IN)
                    .registerStoredProcedureParameter(P_CANTIDAD_CUOTAS,           Long.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FECHA_INICIO_VIGENCIA,     Date.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_FECHA_TERMINO_VIGENCIA,    Date.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_DIA_VENC_PRIMERA_CUOTA,    Date.class,    ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COTIZACION_COMPANIA,    String.class,  ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_COTIZACION_COMPANIA,  String.class,  ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_COTIZACION_PROPUESTA,   String.class,  ParameterMode.IN)
                    .registerStoredProcedureParameter(P_RUTA_COTIZACION_PROPUESTA, String.class,  ParameterMode.IN)
                    .registerStoredProcedureParameter(P_ID_USUARIO,                String.class,  ParameterMode.IN)
                    .registerStoredProcedureParameter(P_TIPO_USUARIO,              String.class,  ParameterMode.IN)
                    // OUT
                    .registerStoredProcedureParameter(VC_ESTADO,                   String.class,  ParameterMode.OUT)
                    .registerStoredProcedureParameter(VC_ESTADO_CREACION,          String.class,  ParameterMode.OUT);

            // Set de parámetros
            sp.setParameter(P_ID_SOLICITUD,              p_id_solicitud);
            sp.setParameter(P_ID_COMPANIA_SEGURO,        p_id_compania_seguro);
            sp.setParameter(P_ID_MONEDA,                 p_id_moneda);
            sp.setParameter(P_VALOR_PRIMA_NETA,          p_valor_prima_neta);
            sp.setParameter(P_VALOR_PRIMA_AFECTA,        p_valor_prima_afecta);
            sp.setParameter(P_VALOR_PRIMA_BRUTA,         p_valor_prima_bruta);
            sp.setParameter(P_ID_MEDIO_DE_PAGO,          p_id_medio_de_pago);
            sp.setParameter(P_ID_BANCO,                  p_id_banco);
            sp.setParameter(P_ID_TIPO_CUENTA,            p_id_tipo_cuenta);
            sp.setParameter(P_NRO_CUENTA,                p_nro_cuenta);
            sp.setParameter(P_CANTIDAD_CUOTAS,           p_cantidad_cuotas);
            sp.setParameter(P_FECHA_INICIO_VIGENCIA,     p_fecha_inicio_vigencia);
            sp.setParameter(P_FECHA_TERMINO_VIGENCIA,    p_fecha_termino_vigencia);
            sp.setParameter(P_DIA_VENC_PRIMERA_CUOTA,    p_dia_vencimiento_primera_cuota);
            sp.setParameter(P_ID_COTIZACION_COMPANIA,    p_id_cotizacion_compania);
            sp.setParameter(P_RUTA_COTIZACION_COMPANIA,  p_ruta_cotizacion_compania);
            sp.setParameter(P_ID_COTIZACION_PROPUESTA,   p_id_cotizacion_propuesta);
            sp.setParameter(P_RUTA_COTIZACION_PROPUESTA, p_ruta_cotizacion_propuesta);
            sp.setParameter(P_ID_USUARIO,                p_id_usuario);
            sp.setParameter(P_TIPO_USUARIO,              p_tipo_usuario);

            // Ejecutar SP
            sp.execute();

            // Recuperar OUTs
            final String vcEstado  = (String) sp.getOutputParameterValue(VC_ESTADO);
            final String vcDetalle = (String) sp.getOutputParameterValue(VC_ESTADO_CREACION);

            // Construir respuesta
            final RegistrarRespuestaCompaniaResponseDto resp = new RegistrarRespuestaCompaniaResponseDto();
            resp.setVcEstado(vcEstado);
            resp.setVcEstadoCreacion(vcDetalle);

            if ("OK".equalsIgnoreCase(vcEstado)) {
                resp.setCodigo(200);
                resp.setMensaje("OK");
            } else {
                resp.setCodigo(400);
                resp.setMensaje((vcDetalle != null && !vcDetalle.isBlank()) ? vcDetalle : "ERROR EN SP");
            }

            return resp;

        } catch (Exception ex) {
            LOGGER.error("Error al invocar SP {}. Causa: {}", SP_NAME, safe(ex.getMessage()));
            throw new RuntimeException("Error al invocar SP " + SP_NAME, ex);
        }
    }

    // ===== Helpers =====
    private static String safe(String v) {
        return v == null ? null : v.replace("\r", " ").replace("\n", " ").trim();
    }
}