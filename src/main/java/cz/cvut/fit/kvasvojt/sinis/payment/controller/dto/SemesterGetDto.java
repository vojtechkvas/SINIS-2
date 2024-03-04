package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SemesterGetDto{

    private Long idSemester;
    private Integer year;
    private Boolean isWinter;
    private LocalDateTime startOfSemester;
    private LocalDateTime endOfSemester;
    private LocalDateTime updatedAt;
    private LocalDateTime startOfMappingPayment;
    private LocalDateTime endOfMappingPayment;
    private MemberGetDto updatedBy;

}
