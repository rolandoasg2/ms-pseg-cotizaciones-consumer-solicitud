package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.RegistrarRespuestaCompaniaRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.RegistrarRespuestaCompaniaService;

import java.math.BigDecimal;


@Service
public class  RegistrarRespuestaCompaniaServiceImpl implements RegistrarRespuestaCompaniaService {
	
		private static final Logger LOGGER = LoggerFactory.getLogger(RegistrarRespuestaCompaniaServiceImpl.class);

	    private final RegistrarRespuestaCompaniaRepository repository;

	    public RegistrarRespuestaCompaniaServiceImpl(final RegistrarRespuestaCompaniaRepository repository) {
	        this.repository = repository;
	    }
	    @Override
	    public RegistrarRespuestaCompaniaResponseDto registrarRespuestaCompania(final RegistrarRespuestaCompaniaRequestDto req)
	            throws PlataformaBaseException, IllegalArgumentException {

	        // ===== Validaciones simples =====
	    	if (req == null)
	    	    throw new IllegalArgumentException("request requerido");
	    	if (req.getP_id_solicitud() == null)
	    	   throw new IllegalArgumentException("p_id_solicitud requerido");
	    	if (req.getP_id_compania_seguro() == null)
	    	    throw new IllegalArgumentException("p_id_compania_seguro requerido");
	    	if (req.getP_id_moneda() == null)
	    	    throw new IllegalArgumentException("p_id_moneda requerido");
	    	if (req.getP_valor_prima_neta() == null || req.getP_valor_prima_neta() <= 0)
	    	    throw new IllegalArgumentException("p_valor_prima_neta debe ser > 0");
	    	if (req.getP_valor_prima_afecta() == null || req.getP_valor_prima_afecta() <= 0)
	    	    throw new IllegalArgumentException("p_valor_prima_afecta debe ser > 0");
	    	if (req.getP_valor_prima_bruta() == null || req.getP_valor_prima_bruta() <= 0)
	    		throw new IllegalArgumentException("p_valor_prima_bruta debe ser > 0");
	    	if (req.getP_id_medio_de_pago() == null)
	    	    throw new IllegalArgumentException("p_id_medio_de_pago requerido");
	    	if (req.getP_id_usuario() == null || req.getP_id_usuario().trim().isEmpty())
	    	    throw new IllegalArgumentException("p_id_usuario requerido");
	    	if (req.getP_tipo_usuario() == null || req.getP_tipo_usuario().trim().isEmpty())
	    	    throw new IllegalArgumentException("p_tipo_usuario requerido");
	        if (LOGGER.isInfoEnabled()) {
	            LOGGER.info("Registrando respuesta de compañía de seguros");
	        }

	        // ===== Llamada al repository (SP) =====
	        final RegistrarRespuestaCompaniaResponseDto r = repository.registrarRespuestaCompania(
	                req.getP_id_solicitud(),
	                req.getP_id_compania_seguro(),
	                req.getP_id_moneda(),
	                req.getP_valor_prima_neta(),
	                req.getP_valor_prima_afecta(),
	                req.getP_valor_prima_bruta(),
	                req.getP_id_medio_de_pago(),
	                req.getP_id_banco(),
	                req.getP_id_tipo_cuenta(),
	                req.getP_nro_cuenta(),
	                req.getP_cantidad_cuotas(),
	                req.getP_fecha_inicio_vigencia(),
	                req.getP_fecha_termino_vigencia(),
	                req.getP_dia_vencimiento_primera_cuota(),
	                req.getP_id_cotizacion_compania(),
	                req.getP_ruta_cotizacion_compania(),
	                req.getP_id_cotizacion_propuesta(),
	                req.getP_ruta_cotizacion_propuesta(),
	                req.getP_id_usuario(),
	                req.getP_tipo_usuario()
	        );

	        if (r == null) {
	            throw new PlataformaBaseException(
	                    "Sin respuesta del SP",
	                    null,
	                    500,
	                    "SP_REGISTRAR_RESP_COMPANIA_SIN_RESP"
	            );
	        }

	        return r;
	    }

	    // ===== Util =====
	    private static boolean isBlank(String v) { 
	        return v == null || v.trim().isEmpty(); 
	    }

}