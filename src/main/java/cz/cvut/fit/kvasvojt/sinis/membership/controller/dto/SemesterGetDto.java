package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.util.Date;

@Data
public class SemesterGetDto {

    private Integer year;
    private Boolean isWinter;
    private Date startOfSemester;
    private Date endOfSemester;
    private Date updatedAt;
    private Date startOfMappingPayment;
    private Date endOfMappingPayment;
    private MemberGetDto updatedBy;

}
