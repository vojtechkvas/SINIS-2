package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrintResponseDto {

    private Long idPrint;
    private boolean isBothSides;
    private List<ResourceUseResponseDto> resourceUses;


}
