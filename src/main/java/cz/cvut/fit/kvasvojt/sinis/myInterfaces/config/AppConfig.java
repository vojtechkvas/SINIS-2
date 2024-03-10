package cz.cvut.fit.kvasvojt.sinis.myInterfaces.config;

import org.modelmapper.ModelMapper;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public Logger logger() {
        return LoggerFactory.getLogger("global_logger");
    }
}
