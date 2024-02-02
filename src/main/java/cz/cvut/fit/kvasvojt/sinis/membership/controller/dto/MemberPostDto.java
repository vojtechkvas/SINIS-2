package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    private String password;

    @NotBlank(message = "Active mail cannot be blank")
    @Email(message = "Invalid email")
    private String activeMail;

    @NotBlank(message = "Note cannot be blank")
    private String note;

    @NotNull(message = "Preferred lang cannot be blank")
    private PreferredLangEnum preferredLang;

}
