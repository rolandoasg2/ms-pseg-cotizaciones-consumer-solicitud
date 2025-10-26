//v5-14092025

package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Ping de aplicación (NO reemplaza a Actuator).
 * Según el arquetipo, la salud real se expone vía /actuator/health.
 * Este endpoint es solo para verificación rápida de disponibilidad de la app.
 */

//@CrossOrigin(origins = "http://localhost:4200", methods = {RequestMethod.GET, RequestMethod.POST})
//@CrossOrigin(origins = "*", methods= {RequestMethod.GET,RequestMethod.POST})
//@CrossOrigin(origins = "${cors.allowed-origin}", methods = {RequestMethod.GET, RequestMethod.POST})
@RestController
@RequestMapping(path = "/cotizaciones", produces = MediaType.TEXT_PLAIN_VALUE) // ← base unificada: /api/ms/v1
public class PingController {

    /** Logger con pattern compatible con Dynatrace (ver logback del arquetipo). */
    private static final Logger LOGGER = LoggerFactory.getLogger(PingController.class);

    /**
     * GET /ms/ping
     * @return "OK" si la aplicación está respondiendo.
     */
    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/ping");
        }
        return ResponseEntity.ok("GET /cotizaciones/ping OK!!!");
    }
   
    
    /**
     * GET /ms/test
     * @return "OK" si la aplicación está respondiendo.
     */
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        if (LOGGER.isInfoEnabled()) {
            LOGGER.info("GET /cotizaciones/test");
        }
        return ResponseEntity.ok("OK");
    }
    
    
}
