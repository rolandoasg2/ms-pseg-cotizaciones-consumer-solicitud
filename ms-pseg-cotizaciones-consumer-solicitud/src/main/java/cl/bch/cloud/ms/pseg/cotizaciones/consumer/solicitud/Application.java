package cl.bch.cloud.ms.pseg.cotizaciones.consumer.solicitud;

import cl.bch.cloud.spring.properties.YamlPropertySourceFactory;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;

/**
 * Aplicación Spring Boot para exponer endpoints del mantenedor.
 * Normas de Banco de Chile:
 * - No exponer datos sensibles en logs.
 * - Cumplir con lineamientos de seguridad del arquetipo BCH.
 */
@SpringBootApplication
@EnableFeignClients
@ServletComponentScan
@ConfigurationProperties
@PropertySources({
    @PropertySource(value = "classpath:osb.properties", ignoreResourceNotFound = true),
    @PropertySource(value = "classpath:rest.properties", ignoreResourceNotFound = true),
    @PropertySource(value = "classpath:bbdd.properties", ignoreResourceNotFound = true),
    @PropertySource(value = "classpath:ms-pseg-cotizaciones-consumer-solicitud.yaml",
                    factory = YamlPropertySourceFactory.class,
                    ignoreResourceNotFound = true)
})
public class Application {

    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);

    @Value("${startup.beans.inspect:false}")
    private boolean inspectBeansAtStartup;

    @Value("${timezone.default:America/Santiago}")
    private String timezoneDefault;

    /**
     * Constructor explícito para cumplir con analizadores de código estático.
     */
    public Application() {
        // Intencionalmente vacío
    }

    /**
     * Registra la hora de arranque y, opcionalmente, lista los beans de Spring si startup.beans.inspect es true.
     * @param ctx Contexto de la aplicación Spring.
     * @return CommandLineRunner para ejecutar en el arranque.
     */
    @Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
        return args -> {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.forLanguageTag("es-CL"));
            LOGGER.info("Context started up at: {}", format.format(ctx.getStartupDate()));

            if (inspectBeansAtStartup) {
                LOGGER.info("Property 'startup.beans.inspect' is set as {}. Let's inspect the beans provided by Spring Boot:", inspectBeansAtStartup);
                String[] beanNames = ctx.getBeanDefinitionNames();
                Arrays.sort(beanNames);
                for (String beanName : beanNames) {
                    LOGGER.info(" {}", beanName);
                }
            } else {
                LOGGER.info("Property 'startup.beans.inspect' is set as {}. Let's jump the beans inspection.", inspectBeansAtStartup);
            }
        };
    }

    /**
     * Establece el TimeZone por defecto basado en la propiedad timezone.default.
     */
    @PostConstruct
    public void started() {
        try {
            TimeZone.setDefault(TimeZone.getTimeZone(timezoneDefault));
            LOGGER.info("Timezone seteado a: [{}]", timezoneDefault);
        } catch (Exception e) {
            LOGGER.warn("Timezone inválido: [{}]. Usando default del sistema.", timezoneDefault);
        }
    }

    /**
     * Arranque estándar de Spring Boot.
     * @param args Argumentos de línea de comandos.
     */
    public static void main(final String[] args) {
        SpringApplication.run(Application.class, args);
    }
}