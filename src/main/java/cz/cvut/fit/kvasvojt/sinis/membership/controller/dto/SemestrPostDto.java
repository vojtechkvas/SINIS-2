package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.Date;

@Data
public class SemestrPostDto {

    @Positive(message = "Year must be a positive integer.")
    private Integer year;

    @NotNull(message = "Boolean is winter cannot be null.")
    private Boolean isWinter;

    @NotNull(message = "Start of semestr cannot be null.")
    private Date startOfSemestr;

    @NotNull(message = "End of semestr cannot be null.")
    private Date endOfSemestr;


    @AssertTrue(message = "Start of semester must be before end of semester.")
    private boolean isValidtime() {
        //        return true;
    return startOfSemestr.before(endOfSemestr);
    }

}
