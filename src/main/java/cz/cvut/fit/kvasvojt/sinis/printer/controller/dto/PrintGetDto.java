package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrintGetDto {

    private boolean isBothSides;
    private List<ResourceUseGetDto> resourceUses;


}
