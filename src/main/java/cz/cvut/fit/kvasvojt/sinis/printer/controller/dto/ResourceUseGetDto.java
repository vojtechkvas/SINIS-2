package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import lombok.Data;

@Data
public class ResourceUseGetDto  {
    private double amount;
    private Resource resource;
}
