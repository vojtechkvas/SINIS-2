package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CountryDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class CountryController extends AbstractController<Country, CountryDto, CountryDto> {

    private final CountryService countryService;


    CountryController(CountryService countryService, ModelMapper modelMapper) {
        super(modelMapper);
        this.countryService = countryService;
    }


    @GetMapping("/countries")
    List<CountryDto> getAll() {
        return convertManyToDTO(countryService.getAll());
    }

    @PostMapping("/countries")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR') or hasRole('ROLE_GOD_ADMIN')")
    public ResponseEntity<?> create(@Validated @RequestBody CountryDto newCountry) {

        try {
            this.countryService.create(convertToEntity(newCountry));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Country already exists.");
        }

        return new ResponseEntity<>(newCountry, HttpStatus.CREATED);
    }

    /*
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
    */
    @Override
    protected Class<Country> getEntityClass() {
        return Country.class;
    }

    @Override
    protected Class<CountryDto> getDtoClass() {
        return CountryDto.class;
    }

    @Override
    protected AbstractService<Country> getService() {
        return countryService;
    }
}
