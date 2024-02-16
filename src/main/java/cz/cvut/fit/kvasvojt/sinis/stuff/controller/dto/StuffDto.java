package cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums.StuffTypeEnum;
import lombok.Data;

@Data
public class StuffDto {

    private StuffTypeEnum type;

    private String description;

}
