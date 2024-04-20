package cz.cvut.fit.kvasvojt.sinis.member.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.PreferredLangEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberAllResponseDto {

    @Schema(defaultValue = "13161")
    private Long idMember;

    @Schema(defaultValue = "Naftenko")
    private String firstName;

    @Schema(defaultValue = "Petrolijevic")
    private String middleName;

    @Schema(defaultValue = "Benzinov")
    private String lastName;

    private CountryDto country;

    @Schema(defaultValue = "false")
    private Boolean identityCheck;

    private MemberResponseDto identityCheckBy;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime identityCheckAt;

    @Schema(defaultValue = "Coralie_Johnson76@hotmail.com")
    private String activeEmail;

    @Schema(defaultValue = "Did not find country")
    private String note;

    @Schema(defaultValue = "CZ")
    private PreferredLangEnum preferredLang;

    @Schema(defaultValue = "Praha")
    private String birthCity;


    @Schema(defaultValue = "2024-04-19T20:44:27")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    @Schema(defaultValue = "null")
    private LocalDateTime deletionRequestAt;
    @Schema(defaultValue = "null")
    private MemberResponseDto deletionRequestBy;
    @Schema(defaultValue = "null")
    private String deletionRequestComment;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime willBeDeleteAt;

}
