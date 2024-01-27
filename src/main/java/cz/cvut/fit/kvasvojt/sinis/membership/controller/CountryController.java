package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CountryDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
@EnableMethodSecurity
public class CountryController {

    private final CountryService countryService;
    private final ModelMapper modelMapper;

    CountryController(CountryService countryService, ModelMapper modelMapper) {
        this.countryService = countryService;
        this.modelMapper = modelMapper;
    }


    @GetMapping("/countries")
    List<CountryDto> getAll() {
        return convertManyToDTO(countryService.getAll());
    }

    @PostMapping("/countries")
   // @Secured("ROLE_NET_ADMIN")
    @PreAuthorize("hasRole('NET_ADMIN')")
    public ResponseEntity<?> create(@Validated @RequestBody CountryDto newCountry)  {

        try {
            this.countryService.create(convertToEntity(newCountry  ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Nationality already exists.");
        }

        return new ResponseEntity<>(newCountry, HttpStatus.CREATED);
    }

    private Country convertToEntity(CountryDto CountryDto) {
        return modelMapper.map(CountryDto, Country.class);
    }

    private CountryDto convertToDto(Country Country) {
        return modelMapper.map(Country, CountryDto.class);
    }

    private List<CountryDto> convertManyToDTO(Iterable<Country> nationality) {
        return StreamSupport.stream(nationality.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
