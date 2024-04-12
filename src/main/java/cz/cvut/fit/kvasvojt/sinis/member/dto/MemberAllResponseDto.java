package cz.cvut.fit.kvasvojt.sinis.member.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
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
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime identityCheckAt;
    private String activeEmail;
    private String note;
    private PreferredLangEnum preferredLang;
    private String birthCity;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime deletionRequestAt;
    private MemberResponseDto deletionRequestBy;
    private String deletionRequestComment;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime willBeDeleteAt;

}
