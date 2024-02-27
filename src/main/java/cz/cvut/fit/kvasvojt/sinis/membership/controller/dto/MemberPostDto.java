package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MemberPostDto {

    @NotBlank(message = "First name cannot be blank")
    private String firstName;

    @NotBlank(message = "Middle name cannot be blank")
    private String middleName;

    @NotBlank(message = "Last name cannot be blank")
    private String lastName;

    @NotNull(message = "Identity check cannot be blank")
    private Boolean identityCheck;

    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{8,}$",
            message = "Password must contain at least one digit, one lowercase letter, one uppercase letter, and be at least 8 characters long.")
    private String password;

    @NotBlank(message = "Active email cannot be blank")
    @Email(message = "Invalid email")
    private String activeEmail;

    @NotBlank(message = "Note cannot be blank")
    private String note;

    @NotNull(message = "Preferred lang cannot be blank")
    private PreferredLangEnum preferredLang;

    @Size(max = 3, message = "CountryShort must be at most 3 characters long")
    @NotBlank(message = "Country cannot be blank.")
    private String countryShort;

    @NotBlank(message = "Birth city cannot be blank.")
    private String birthCity;
}
