package cz.cvut.fit.kvasvojt.sinis.modules.member.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.PreferredLangEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MemberCreateDto {
    @Schema(example = "Naftenko")
    @NotBlank(message = "First name cannot be blank")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String firstName;

    @Schema(example = "Petrolijevic")
    @NotBlank(message = "Middle name cannot be blank")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String middleName;

    @Schema(example = "Benzinov")
    @NotBlank(message = "Last name cannot be blank")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String lastName;

    @Schema(example = "false")
    @NotNull(message = "Identity check cannot be blank")
    private Boolean identityCheck;

    @Schema(example = "Aa123456")
    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{8,}$",
            message = "Password must contain at least one digit, one lowercase letter, one uppercase letter, and be at least 8 characters long.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String password;

    @Schema(example = "{{$randomEmail}}")
    @NotBlank(message = "Active email cannot be blank")
    @Email(message = "Invalid email")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String activeEmail;

    @Schema(example = "Did not find country")
    @NotBlank(message = "Note cannot be blank")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String note;

    @Schema(example = "CZ")
    @NotNull(message = "Preferred lang cannot be blank")
    private PreferredLangEnum preferredLang;

    @Schema(example = "CZE")
    @Size(max = 3, message = "CountryShort must be at most 3 characters long")
    @NotBlank(message = "Country cannot be blank.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String countryShort;

    @Schema(example = "Praha")
    @NotBlank(message = "Birth city cannot be blank.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String birthCity;
}
