package cz.cvut.fit.kvasvojt.sinis.session.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.DeviceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.PortResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionResponseDto extends RecordableEntityResponseDto {

    private LocalDateTime sessionStart;

    private LocalDateTime sessionStop;

    private String macAddress;

    private Integer sessionId;

    private String switchName;

    private String postName;

    private DeviceResponseDto device;

    private PortResponseDto port;

    private List<SessionAddressResponseDto> addresses;
}
