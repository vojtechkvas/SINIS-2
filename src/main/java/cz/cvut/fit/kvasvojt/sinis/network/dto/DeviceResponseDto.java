package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceResponseDto extends RecordableDeleteEntityResponseDto {


    @Schema(defaultValue = "52")
    private Long idDevice;

    @Schema(defaultValue = "9B-31-47-FB-7E-9F")
    private String macAddress;

    @Schema(defaultValue = "NOTEBOOK")
    private DeviceTypeEnum type;

    @Schema(defaultValue = "kacey.biz")
    private String dns;

    @Schema(defaultValue = "My HP")
    private String description;

    @Schema(defaultValue = "false")
    private boolean isEnableIp6;


    @Schema(defaultValue = "c000:4fdb:4124:9fc8:27fb:b3ae:e04a:f901")
    private InetAddress ipv6;

    private IPAddressResponseDto ipAddress;

    private MemberResponseDto member;


}
