package cz.cvut.fit.kvasvojt.sinis.member.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberResponseDto {

    @Schema(defaultValue = "111")
    private Long idMember;

    @Schema(defaultValue = "Naftenko")
    private String firstName;

    @Schema(defaultValue = "Petrolijevic")
    private String middleName;

    @Schema(defaultValue = "Benzinov")
    private String lastName;

    @Schema(defaultValue = "true")
    private Boolean identityCheck;

    @Schema(defaultValue = "Harvey_Gerhold@hotmail.com")
    private String activeEmail;

    @Schema(defaultValue = "ENG")
    private String preferredLang;

    @Schema(defaultValue = "null")
    private LocalDateTime willBeDeleteAt;
}
