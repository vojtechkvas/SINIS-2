package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import lombok.Data;

@Data
public class ElectionTypeResponseDto {

    private ElectionTypeEnum type;
    private String description;
    private Double minPercentage;

}
