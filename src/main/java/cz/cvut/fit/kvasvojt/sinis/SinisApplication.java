package cz.cvut.fit.kvasvojt.sinis;

import cz.cvut.fit.kvasvojt.sinis.config.FileStorageProperties;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import java.util.TimeZone;

@SpringBootApplication
@EnableConfigurationProperties({
        FileStorageProperties.class
})
public class SinisApplication {

    public static void main(String[] args) {
        SpringApplication.run(SinisApplication.class, args);
    }

    @PostConstruct
    void started() {
        TimeZone.setDefault(TimeZone.getTimeZone("Europe/Prague"));
    }
}
