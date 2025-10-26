package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosRequestDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.dtos.ListarBeneficiariosResponseDto;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.exceptions.PlataformaBaseException;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.repositories.ListarBeneficiariosRepository;
import cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.services.ListarBeneficiariosService;

@Service
public class ListarBeneficiariosServiceImpl implements ListarBeneficiariosService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ListarBeneficiariosServiceImpl.class);

    private final ListarBeneficiariosRepository repository;

    public ListarBeneficiariosServiceImpl(final ListarBeneficiariosRepository repository) {
        this.repository = repository;
    }

    @Override
    public ListarBeneficiariosResponseDto listar(final ListarBeneficiariosRequestDto req)
            throws PlataformaBaseException, IllegalArgumentException {

        // Validaciones mínimas (presencia)
        if (req == null) throw new IllegalArgumentException("request requerido");
        if (req.getP_id_solicitud() == null) throw new IllegalArgumentException("p_id_solicitud requerido");

        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("Listando beneficiarios solicitud={}", req.getP_id_solicitud());
        }

        final ListarBeneficiariosResponseDto r = repository.listar(req.getP_id_solicitud());
        if (r == null) {
            throw new PlataformaBaseException("Sin respuesta del SP", null, 500, "SP_LISTAR_BENEFICIARIOS_SIN_RESP");
        }

        // Normalización sin pisar códigos ya definidos por el repo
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
            // Completar mensaje si el repo no lo puso
            r.setMensaje("OK".equalsIgnoreCase(r.getVcEstado())
                    ? "OK"
                    : (!isBlank(r.getVcEstadoCreacion()) ? r.getVcEstadoCreacion() : "ERROR EN SP"));
        }

        return r;
    }

    private static boolean isBlank(String v) { return v == null || v.trim().isEmpty(); }
}
