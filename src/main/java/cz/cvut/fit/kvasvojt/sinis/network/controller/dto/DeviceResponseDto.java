package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceResponseDto extends CreatedDeletedResponseDto {

    private Long idDevice;
    private String macAddress;
    private DeviceTypeEnum type;
    private InetAddress ipv6;
    private InetAddress dns;
    private LocalDateTime lastActivity;
    private String description;
    private boolean isEnableIp6;
    private MemberResponseDto member;
//    private String ipv4;
    private IPAddressResponseDto ipAddress;
}
