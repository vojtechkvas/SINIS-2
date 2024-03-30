package cz.cvut.fit.kvasvojt.sinis.session.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.DeviceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.PortResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionResponseDto extends CreatedResponseDto {

    private LocalDateTime sessionStart;

    private LocalDateTime sessionStop;

    private String macAddress;

    private Integer radius;

    private InetAddress ipv4;

    private InetAddress ipv6;

    private String switchName;

    private String postName;

    private DeviceResponseDto device;

    private PortResponseDto port;
}
