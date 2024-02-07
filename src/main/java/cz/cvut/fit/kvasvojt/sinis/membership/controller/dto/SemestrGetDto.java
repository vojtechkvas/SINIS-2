package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import lombok.Data;

import java.util.Date;

@Data
public class SemestrGetDto {


    private Integer year;

    private Boolean isWinter;

    private Date startOfSemestr;

    private Date endOfSemestr;

    private Date updatedAt;

  private MemberGetDto updatedBy;

}
