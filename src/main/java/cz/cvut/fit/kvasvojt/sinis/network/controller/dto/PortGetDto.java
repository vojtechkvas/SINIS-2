package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class PortGetDto extends CreatedDeletedGetDto {

    private String name;
    private SocketGetDto socket;

}
