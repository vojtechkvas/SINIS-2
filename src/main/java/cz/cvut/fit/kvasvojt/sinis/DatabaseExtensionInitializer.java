package cz.cvut.fit.kvasvojt.sinis;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseExtensionInitializer {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseExtensionInitializer.class);
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public DatabaseExtensionInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void initializeExtensions() {
        try {
            logger.info("Attempting to create unaccent extension");
            jdbcTemplate.execute("CREATE EXTENSION IF NOT EXISTS unaccent;");
            logger.info("Successfully created unaccent extension");
        } catch (Exception e) {
            logger.error("Failed to create unaccent extension: {}", e.getMessage());
            // You might want to handle the error or rethrow it depending on your requirements
            // If the extension is critical, you might want to fail the application startup
            // throw new RuntimeException("Critical database extension 'unaccent' could not be created", e);
        }
    }

    // You could add methods to check if the extension exists
    public boolean isUnaccentExtensionInstalled() {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM pg_extension WHERE extname = 'unaccent'",
                Integer.class
        );
        return count != null && count > 0;
    }
}