package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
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

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "22024-04-15T18:36:06")
    @NotNull(message = "Start of semester cannot be null.")
    private LocalDateTime startOfSemester;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "22025-08-31T18:36:06")
    @NotNull(message = "End of semester cannot be null.")
    private LocalDateTime endOfSemester;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "22023-08-15T18:36:06")
    @NotNull(message = "Start of mapping payment cannot be null.")
    private LocalDateTime startOfMappingPayment;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "22025-08-31T23:59:59")
    @NotNull(message = "End of mapping payment cannot be null.")
    private LocalDateTime endOfMappingPayment;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2024-08-31T23:59:59")
    private LocalDateTime updatedAt;

    private MemberResponseDto updatedBy;

}
