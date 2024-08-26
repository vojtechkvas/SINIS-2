package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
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
    private boolean isWinter;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2224-04-15T18:36:06")
    @NotNull(message = "Start of semester cannot be null.")
    private LocalDateTime startOfSemester;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2225-08-31T18:36:06")
    @NotNull(message = "End of semester cannot be null.")
    private LocalDateTime endOfSemester;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2223-08-15T18:36:06")
    @NotNull(message = "Start of mapping payment cannot be null.")
    private LocalDateTime startOfMappingPayment;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2225-08-31T23:59:59")
    @NotNull(message = "End of mapping payment cannot be null.")
    private LocalDateTime endOfMappingPayment;

    @Schema(hidden = true)
    @AssertTrue(message = "Start of semester must be before end of semester.")
    public boolean isStartOfSemesterBeforeEndOfSemester() {
        if (startOfSemester == null || endOfSemester == null) {
            return false;
        }
        return startOfSemester.isBefore(endOfSemester);
    }


    @Schema(hidden = true)
    @AssertTrue(message = "Start of mapping payment must be before end of mapping payment.")
    public boolean isStartOfMappingPaymentBeforeEndOfMappingPayment() {
        if (startOfMappingPayment == null || endOfMappingPayment == null) {
            return false;
        }
        return startOfMappingPayment.isBefore(endOfMappingPayment);
    }
}
