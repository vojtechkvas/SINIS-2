package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.net.InetAddress;
import java.time.LocalDateTime;

@Data
public class DeviceGetDto extends CreatedDeletedGetDto {


    private String macAddress;

    private DeviceTypeEnum type;

    private InetAddress ipv6;
    private InetAddress dns;
    private LocalDateTime lastActivity;
    private String description;

    private boolean isEnableIp6;

    private MemberGetDto member;


//    private String ipv4;


    private IPAddressGetDto ipAddress;
}
