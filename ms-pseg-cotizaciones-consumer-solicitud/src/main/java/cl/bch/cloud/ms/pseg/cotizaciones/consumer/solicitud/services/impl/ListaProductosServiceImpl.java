package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListaProductosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListaProductosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListaProductosService;

/**
 * Implementación del servicio ListaProductos.
 * - Valida el request (null checks mínimos).
 * - Loguea en INFO/DEBUG sin exponer datos sensibles.
 * - Delegación al repositorio; si este retorna null, se levanta excepción controlada.
 */
@Service
public class ListaProductosServiceImpl implements ListaProductosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListaProductosServiceImpl.class);

    private final ListaProductosRepository repository;

    public ListaProductosServiceImpl(final ListaProductosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListaProductosResponseDto listar(final ListaProductosRequestDto req) throws PlataformaBaseException {

        if (req == null) {
            throw new IllegalArgumentException("request requerido");
        }
        if (req.getIdRubro() == null) { // <- usa camelCase del DTO (JSON sigue siendo p_id_rubro)
            throw new IllegalArgumentException("p_id_rubro requerido");
        }

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando productos (tipos de seguro) por rubro");
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("listaProductos p_id_rubro={}", maskId(req.getIdRubro()));
        }

        final ListaProductosResponseDto response = repository.listar(req.getIdRubro());
        if (response == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTA_PRODUCTOS_SIN_RESP");
        }

        return response;
    }

    /** Enmascara IDs de negocio: deja solo las últimas 4 cifras. */
    private static String maskId(final Long id) {
        if (id == null) {
            return null;
        }
        final String s = id.toString();
        return s.length() <= 4 ? "***" : ("***" + s.substring(s.length() - 4));
    }
}
