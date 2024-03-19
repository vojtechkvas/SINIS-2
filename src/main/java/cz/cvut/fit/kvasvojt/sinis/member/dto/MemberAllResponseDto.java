package cz.cvut.fit.kvasvojt.sinis.member.dto;


import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.PreferredLangEnum;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberAllResponseDto {

    private Long idMember;
    private String firstName;
    private String middleName;
    private String lastName;
    private CountryDto country;
    private Boolean identityCheck;
    private MemberResponseDto identityCheckBy;
    private LocalDateTime identityCheckAt;
    private String activeEmail;
    private String note;
    private PreferredLangEnum preferredLang;
    private String birthCity;
    private LocalDateTime createdAt;
    private LocalDateTime deletionRequestAt;
    private MemberResponseDto deletionRequestBy;
    private String deletionRequestComment;
    private LocalDateTime willBeDeleteAt;

}
