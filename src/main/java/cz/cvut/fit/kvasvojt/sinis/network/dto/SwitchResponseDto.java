package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class SwitchResponseDto extends CreatedDeletedResponseDto {
    private Long idSwitch;
    private String name;
}
