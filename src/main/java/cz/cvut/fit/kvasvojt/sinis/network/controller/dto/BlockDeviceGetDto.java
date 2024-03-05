package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockDeviceGetDto extends CreatedDeletedGetDto {

    private Long idBlockDevice;
    private String messageForBlockMember;
    private LocalDateTime blockedEnd;
}
