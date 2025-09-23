package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.net.InetAddress;

@Data
public class StaticIpAddressResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "55")
    private Long idStaticIpAddress;

    @Schema(example = "147.32.110.4")
    private InetAddress ipAddress;

    @Schema(example = "True")
    private boolean isAssignable;

    private IpPoolResponseDto ipPool;
}
