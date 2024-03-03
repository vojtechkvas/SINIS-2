package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberGetDto {

    private Long idMember;

    private String firstName;

    private String middleName;

    private String lastName;

    private Boolean identityCheck;

    //  private Integer identityCheckBy;

    private String activeEmail;

    private String note;

    private LocalDateTime willBeDeleteAt;

    private String preferredLang;

}
