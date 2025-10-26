package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories;

import java.math.BigDecimal;
import java.sql.Date;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.RegistrarRespuestaCompaniaResponseDto;

public interface RegistrarRespuestaCompaniaRepository {
		RegistrarRespuestaCompaniaResponseDto registrarRespuestaCompania(Long p_id_solicitud, Long p_id_compania_seguro,
				Long p_id_moneda, Long p_valor_prima_neta, Long p_valor_prima_afecta, Long p_valor_prima_bruta,
				Long p_id_medio_de_pago, Long p_id_banco, Long p_id_tipo_cuenta, String p_nro_cuenta,
				Long p_cantidad_cuotas, java.util.Date p_fecha_inicio_vigencia, java.util.Date p_fecha_termino_vigencia,
				java.util.Date p_dia_vencimiento_primera_cuota, String p_id_cotizacion_compania,
				String p_ruta_cotizacion_compania, String p_id_cotizacion_propuesta, String p_ruta_cotizacion_propuesta,
				String p_id_usuario, String p_tipo_usuario);
	}


