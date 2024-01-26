package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Date;

@Data
public class MemberPostDto {

    @NotBlank(message = "First name cannot be blank")
    private String firstName;

    @NotBlank(message = "Middle name cannot be blank")
    private String middleName;

    @NotBlank(message = "Last name cannot be blank")
    private String lastName;

    @NotBlank(message = "Identity check cannot be blank")
    private Boolean identityCheck;

    private Integer identityCheckBy;

   // private String password;

   // private String password2;

    @NotBlank(message = "Active mail cannot be blank")
    private String activeMail;

    @NotBlank(message = "Note cannot be blank")
    private String note;

    @NotBlank(message = "Date agreement ends cannot be blank")
    private Date dateAgreementEnds;

    @NotBlank(message = "Preferred lang cannot be blank")
    private PreferredLangEnum preferredLang;

}
