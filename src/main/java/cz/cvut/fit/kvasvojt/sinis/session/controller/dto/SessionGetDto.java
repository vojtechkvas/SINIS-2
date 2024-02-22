package cz.cvut.fit.kvasvojt.sinis.session.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.time.LocalDateTime;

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
}
