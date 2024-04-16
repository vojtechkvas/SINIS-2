package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.member.dto.CountryDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@Tag(name = "Member" )
@RestController
public class CountryController extends AbstractModelMapperController<Country, CountryDto, CountryDto> {

    private final CountryService countryService;


    CountryController(CountryService countryService, ModelMapper modelMapper) {
        super(modelMapper);
        this.countryService = countryService;
    }

    @Operation(
            summary = "Get all countries",
            description = "Get all countries for address creation and birth country."
    )
    @GetMapping("/countries")
    public Collection<CountryDto> getAll() {
        return convertManyToDTO(countryService.getAllSorted());
    }

    @Operation(
            summary = "Create country",
            description = "Create country for address creation and birth country."
    )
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
