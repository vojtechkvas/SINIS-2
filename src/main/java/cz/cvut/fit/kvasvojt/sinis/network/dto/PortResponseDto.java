package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PortResponseDto extends CreatedDeletedResponseDto {

    private Long idPort;
    private String name;
    private SocketResponseDto socket;

}
