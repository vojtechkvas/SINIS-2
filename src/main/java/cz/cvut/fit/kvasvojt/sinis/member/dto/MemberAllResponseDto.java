package cz.cvut.fit.kvasvojt.sinis.member.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.PreferredLangEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemberAllResponseDto {

    @Schema(example = "13161")
    private Long idMember;

    @Schema(example = "Naftenko")
    private String firstName;

    @Schema(example = "Petrolijevic")
    private String middleName;

    @Schema(example = "Benzinov")
    private String lastName;

    private CountryDto country;

    @Schema(example = "false")
    private Boolean identityCheck;

    private MemberResponseDto identityCheckBy;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime identityCheckAt;

    @Schema(example = "Coralie_Johnson76@hotmail.com")
    private String activeEmail;

    @Schema(example = "Did not find country")
    private String note;

    @Schema(example = "CZ")
    private PreferredLangEnum preferredLang;

    @Schema(example = "Praha")
    private String birthCity;


    @Schema(example = "2024-04-19T20:44:27")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    @Schema(example = "null")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime deletionRequestAt;
    @Schema(example = "null")
    private MemberResponseDto deletionRequestBy;
    @Schema(example = "null")
    private String deletionRequestComment;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime willBeDeleteAt;

}
