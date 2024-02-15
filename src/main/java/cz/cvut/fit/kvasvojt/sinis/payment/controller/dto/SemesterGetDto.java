package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import jakarta.persistence.Column;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class SemesterGetDto {

    private Integer year;
    private Boolean isWinter;
    private LocalDateTime startOfSemester;
    private LocalDateTime endOfSemester;
    private LocalDateTime updatedAt;
    private LocalDateTime startOfMappingPayment;
    private LocalDateTime endOfMappingPayment;
    private MemberGetDto updatedBy;

}
