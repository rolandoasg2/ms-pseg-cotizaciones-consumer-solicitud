package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.listeners;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ApplicationEventListener {
    @EventListener
    public void handleEvent(Object event) {
        // Lógica para manejar eventos (puede estar vacío por ahora)
    }
}