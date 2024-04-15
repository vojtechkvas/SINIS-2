package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.member.dto.CountryDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CountryController extends AbstractModelMapperController<Country, CountryDto, CountryDto> {

    private final CountryService countryService;


    CountryController(CountryService countryService, ModelMapper modelMapper) {
        super(modelMapper);
        this.countryService = countryService;
    }


    @GetMapping("/countries")
    Iterable<CountryDto> getAll() {
        return convertManyToDTO(countryService.getAllSorted());
    }

    @PostMapping("/countries")
    @PreAuthorize("@memberAuthorization.isRegistrar(authentication)")
    public ResponseEntity<CountryDto> create(@Validated @RequestBody CountryDto newCountry) {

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
