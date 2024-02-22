package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ValidVotersTypeEnum;
import lombok.Data;

@Data
public class ValidVotersDto {

    private ValidVotersTypeEnum type;

    private String description;

}
