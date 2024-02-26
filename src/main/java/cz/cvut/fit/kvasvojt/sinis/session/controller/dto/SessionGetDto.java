package cz.cvut.fit.kvasvojt.sinis.session.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.DeviceGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.PortGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionGetDto extends CreatedGetDto {

    private LocalDateTime sessionStart;

    private LocalDateTime sessionStop;

    private String macAddress;

    private Integer radius;

    private InetAddress ipv4;

    private InetAddress ipv6;

    private String switchName;

    private String postName;

    private DeviceGetDto device;

    private PortGetDto port;
}
