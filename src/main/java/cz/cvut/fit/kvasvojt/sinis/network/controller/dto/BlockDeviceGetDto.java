package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BlockDeviceGetDto extends CreatedDeletedGetDto {
    private String messageForBlockMember;
    private LocalDateTime blockedEnd;
}
