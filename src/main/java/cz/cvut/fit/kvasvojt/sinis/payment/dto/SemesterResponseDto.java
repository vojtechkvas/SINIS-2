package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SemesterResponseDto {

    @Schema(example = "1757")
    private Long idSemester;

    @Schema(example = "2024")
    private Integer year;

    @Schema(example = "true")
    private Boolean isWinter;

    @Schema(example = "2024-04-15T18:36:06")
    private LocalDateTime startOfSemester;

    @Schema(example = "2025-08-31T18:36:06")
    private LocalDateTime endOfSemester;


    @Schema(example = "5024-04-21T07:49:10")
    private LocalDateTime startOfMappingPayment;

    @Schema(example = "5024-04-21T07:50:50")
    private LocalDateTime endOfMappingPayment;

    @Schema(example = "2024-04-21T09:49:10.739143201")
    private LocalDateTime updatedAt;

    private MemberResponseDto updatedBy;

}
