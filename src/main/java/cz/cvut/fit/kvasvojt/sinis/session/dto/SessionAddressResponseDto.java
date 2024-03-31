package cz.cvut.fit.kvasvojt.sinis.session.dto;

import lombok.Data;

import java.net.InetAddress;
import java.time.LocalDateTime;


@Data
public class SessionAddressResponseDto {

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private InetAddress address;


}
