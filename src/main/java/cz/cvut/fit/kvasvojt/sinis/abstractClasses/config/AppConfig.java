package cz.cvut.fit.kvasvojt.sinis.abstractClasses.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Set the matching strategy
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
/*
        // Define the mapping configurations
        modelMapper.typeMap(PortCreateDto.class, Port.class)
                .addMappings(mapper -> mapper.map(PortCreateDto::getIdSocket, Port::setIdPort));
*/
        return modelMapper;
    }
}
