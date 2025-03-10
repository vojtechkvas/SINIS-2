package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StaticIpAddressAssociatedResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "55")
    private Long idStaticIpAddressAssociated;


    private StaticIpAddressResponseDto staticIpAddress;
    private DeviceResponseWithoutAssociatedStaticIpAddressDto device;
}
