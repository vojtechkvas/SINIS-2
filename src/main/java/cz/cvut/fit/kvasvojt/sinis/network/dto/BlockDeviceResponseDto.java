package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockDeviceResponseDto extends CreatedDeletedResponseDto {

    private Long idBlockDevice;
    private String messageForBlockMember;
    private LocalDateTime blockedEnd;
}
