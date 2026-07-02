package ma.ens.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggingConfig {

    private static final Logger logger = LoggerFactory.getLogger(LoggingConfig.class);

    @PostConstruct
    public void init() {
        logger.info("=== Configuration du logging initialisée ===");
        logger.info("Application TP8 Monitoring démarrée avec succès");
        logger.debug("Mode DEBUG activé pour ma.ens.tp8monitoring");
    }
}
