package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.enums.DeviceTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.MembershipResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collection;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceResponseDto extends RecordableDeleteEntityResponseDto {


    @Schema(example = "52")
    private Long idDevice;

    @Schema(example = "9B-31-47-FB-7E-9F")
    private String macAddress;

    @Schema(example = "NOTEBOOK")
    private DeviceTypeEnum type;

    @Schema(example = "kacey.biz")
    private String dns;

    @Schema(example = "My HP")
    private String description;

    @Schema(example = "false")
    private boolean isEnableIpv6;

    private List<StaticIpAddressAssociatedWithoutDeviceResponseDto> staticIpAddressAssociateds;

    private MemberResponseDto member;


}
