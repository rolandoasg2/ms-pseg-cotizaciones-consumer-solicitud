package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarPadreHijoResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarPadreHijoRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarPadreHijoService;

/**
 * Implementación del servicio ListaPadreHijo.
 * - Valida el request .
 * - Loguea en INFO/DEBUG sin exponer datos sensibles.
 * - Delegación al repositorio; si este retorna null, se levanta excepción controlada.
 */

@Service
public class ListarPadreHijoServiceImpl implements ListarPadreHijoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarPadreHijoServiceImpl.class);

    private final ListarPadreHijoRepository repository;

    public ListarPadreHijoServiceImpl(final ListarPadreHijoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarPadreHijoResponseDto listar(final ListarPadreHijoRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        if (req == null) throw new IllegalArgumentException("request requerido");
        if (isBlank(req.getId_listapadre())) throw new IllegalArgumentException("id_listapadre requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listar hijos por padre");
        }

        final ListarPadreHijoResponseDto r = repository.listar(req.getId_listapadre().trim());
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_PADRE_HIJO_SIN_RESP");
        }
        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
}
