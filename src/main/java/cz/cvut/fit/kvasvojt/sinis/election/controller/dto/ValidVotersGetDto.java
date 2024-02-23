package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ValidVotersTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class ValidVotersGetDto extends CreatedDeletedGetDto {

    private ValidVotersTypeEnum name;

    private String description;

    private Double minPercentage;

}
