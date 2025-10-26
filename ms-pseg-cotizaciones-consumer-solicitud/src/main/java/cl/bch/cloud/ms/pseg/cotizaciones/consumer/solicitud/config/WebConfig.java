package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración de CORS para el proyecto.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final Environment env;

    public WebConfig(Environment env) {
        this.env = env;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        String originsCfg = env.getProperty("cors.allowed-origins", "*");
        boolean allowCredentials = env.getProperty("cors.allow-credentials", Boolean.class, false);

        String[] origins = (originsCfg == null || originsCfg.isBlank())
                ? new String[]{"*"}
                : originsCfg.split("\\s*,\\s*");

        var reg = registry.addMapping("/**")
                .allowedMethods("*")
                .allowedHeaders("*")
                .exposedHeaders("Location", "Content-Disposition")
                .maxAge(3600);

        boolean isWildcard = origins.length == 1 && "*".equals(origins[0]);

        if (allowCredentials) {
            reg.allowCredentials(true);
            if (isWildcard) {
                reg.allowedOriginPatterns("*");
            } else {
                reg.allowedOriginPatterns(origins);
            }
        } else {
            reg.allowCredentials(false);
            if (isWildcard) {
                reg.allowedOrigins("*");
            } else {
                reg.allowedOrigins(origins);
            }
        }
    }
}