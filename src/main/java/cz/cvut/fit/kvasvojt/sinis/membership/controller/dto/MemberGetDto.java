package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import lombok.Data;

import java.util.Date;

@Data
public class MemberGetDto {


    private String firstName;

    private String middleName;

    private String lastName;

    private Boolean identityCheck;

    //  private Integer identityCheckBy;

    // private String password;

    // private String password2;

    private String activeMail;

    private String note;

    private Date dateAgreementEnds;

    private String preferredLang;

}
