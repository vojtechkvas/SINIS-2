package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SemesterCreateDto {

    @Schema(example = "2024")
    @Positive(message = "Year must be a positive integer.")
    private Integer year;

    @Schema(example = "true")
    @NotNull(message = "Boolean is winter cannot be null.")
    private Boolean isWinter;

    @Schema(example = "2024-04-15T18:36:06")
    @NotNull(message = "Start of semester cannot be null.")
    private LocalDateTime startOfSemester;

    @Schema(example = "2025-08-31T18:36:06")
    @NotNull(message = "End of semester cannot be null.")
    private LocalDateTime endOfSemester;

    @Schema(example = "2023-08-15T18:36:06")
    @NotNull(message = "Start of mapping payment cannot be null.")
    private LocalDateTime startOfMappingPayment;

    @Schema(example = "2025-08-31T23:59:59")
    @NotNull(message = "End of mapping payment cannot be null.")
    private LocalDateTime endOfMappingPayment;

    @AssertTrue(message = "Start of semester must be before end of semester.")
    public boolean isStartOfSemesterBeforeEndOfSemester() {
        return startOfSemester.isBefore(endOfSemester);
    }


    @AssertTrue(message = "Start of mapping payment must be before end of mapping payment.")
    public boolean isStartOfMappingPaymentBeforeEndOfMappingPayment() {
        return startOfMappingPayment.isBefore(endOfMappingPayment);
    }
}
