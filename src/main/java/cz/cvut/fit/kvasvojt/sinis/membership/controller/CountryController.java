package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CountryDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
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

@RestController
public class CountryController extends MyModelMapper<Country, CountryDto, CountryDto> {

    private final CountryService countryService;


    CountryController(CountryService countryService, ModelMapper modelMapper) {
        super(modelMapper);
        this.countryService = countryService;
    }


    @GetMapping("/countries")
    List<CountryDto> getAll() {
        return convertManyToDTO(countryService.getAllSorted());
    }

    @PostMapping("/countries")
    //  @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR') or hasRole('ROLE_GOD_ADMIN')")
    public ResponseEntity<?> create(@Validated @RequestBody CountryDto newCountry) {

        this.countryService.create(convertToEntity(newCountry));

        return new ResponseEntity<>(newCountry, HttpStatus.CREATED);
    }

    @Override
    protected Class<Country> getEntityClass() {
        return Country.class;
    }

    @Override
    protected Class<CountryDto> getDtoClass() {
        return CountryDto.class;
    }

}
