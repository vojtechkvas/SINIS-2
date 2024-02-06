package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CountryDto {


    @NotBlank(message = "CountryShort cannot be blank")
    @Size(max = 3, message = "countryShort must be at most 3 characters long")
    private String countryShort;

    @NotBlank(message = "CountryLong cannot be blank")
    private String countryLong;

}
