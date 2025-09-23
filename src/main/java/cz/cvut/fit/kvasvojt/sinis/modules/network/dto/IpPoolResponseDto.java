package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class IpPoolResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "10")
    private Long idIpPool;

    @Schema(example = "ethernet")
    private String name;
}
