package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import lombok.Data;

@Data
public class ResourceUseResponseDto  {
    private double amount;
    private Resource resource;
}
