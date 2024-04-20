package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.PreferredLangEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MemberCreateDto {
    @Schema(defaultValue = "Naftenko")
    @NotBlank(message = "First name cannot be blank")
    private String firstName;

    @Schema(defaultValue = "Petrolijevic")
    @NotBlank(message = "Middle name cannot be blank")
    private String middleName;

    @Schema(defaultValue = "Benzinov")
    @NotBlank(message = "Last name cannot be blank")
    private String lastName;

    @Schema(defaultValue = "false")
    @NotNull(message = "Identity check cannot be blank")
    private Boolean identityCheck;

    @Schema(defaultValue = "Aa123456")
    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{8,}$",
            message = "Password must contain at least one digit, one lowercase letter, one uppercase letter, and be at least 8 characters long.")
    private String password;

    @Schema(defaultValue = "{{$randomEmail}}")
    @NotBlank(message = "Active email cannot be blank")
    @Email(message = "Invalid email")
    private String activeEmail;

    @Schema(defaultValue = "Did not find country")
    @NotBlank(message = "Note cannot be blank")
    private String note;

    @Schema(defaultValue = "CZ")
    @NotNull(message = "Preferred lang cannot be blank")
    private PreferredLangEnum preferredLang;

    @Schema(defaultValue = "CZE")
    @Size(max = 3, message = "CountryShort must be at most 3 characters long")
    @NotBlank(message = "Country cannot be blank.")
    private String countryShort;

    @Schema(defaultValue = "Praha")
    @NotBlank(message = "Birth city cannot be blank.")
    private String birthCity;
}
