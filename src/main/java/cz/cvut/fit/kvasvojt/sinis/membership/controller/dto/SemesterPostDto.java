package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.Date;

@Data
public class SemesterPostDto {

    @Positive(message = "Year must be a positive integer.")
    private Integer year;

    @NotNull(message = "Boolean is winter cannot be null.")
    private Boolean isWinter;

    @NotNull(message = "Start of semester cannot be null.")
    private Date startOfSemester;

    @NotNull(message = "End of semester cannot be null.")
    private Date endOfSemester;


    @NotNull(message = "Start of mapping payment cannot be null.")
    private Date startOfMappingPayment;
    @NotNull(message = "End of mapping payment cannot be null.")
    private Date endOfMappingPayment;

    @AssertTrue(message = "Start of semester must be before end of semester.")
    public boolean isStartOfSemesterBeforeEndOfSemester() {
        return startOfSemester.before(endOfSemester);
    }


    @AssertTrue(message = "Start of semester must be before end of semester.")
    public boolean isStartOfMappingPaymentBeforeEndOfMappingPayment() {
        return startOfMappingPayment.before(endOfMappingPayment);
    }
}
