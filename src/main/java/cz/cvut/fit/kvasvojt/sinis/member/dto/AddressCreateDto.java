package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AddressCreateDto extends MemberCreateDto {

    @Schema(defaultValue = "CZE")
    @Size(max = 3, message = "CountryShort must be at most 3 characters long")
    @NotBlank(message = "Country cannot be blank.")
    private String countryShort;

    @Schema(defaultValue = "Kolín")
    @NotBlank(message = "City cannot be blank.")
    private String city;

    @Schema(defaultValue = "Pražská")
    @NotBlank(message = "Street cannot be blank.")
    private String street;

    @Schema(defaultValue = "10")
    @Positive(message = "Street number must be a positive integer.")
    private int streetNumber;

}
