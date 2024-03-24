package cz.cvut.fit.kvasvojt.sinis.member.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberResponseDto {

    private Long idMember;
    private String firstName;
    private String middleName;
    private String lastName;
    private Boolean identityCheck;
    private String activeEmail;
    private String preferredLang;
    private LocalDateTime willBeDeleteAt;

}
