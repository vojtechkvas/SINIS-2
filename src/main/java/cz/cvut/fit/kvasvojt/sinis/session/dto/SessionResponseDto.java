package cz.cvut.fit.kvasvojt.sinis.session.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.DeviceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.PortResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionResponseDto extends RecordableEntityResponseDto {

    @Schema(example = "2023-08-15T18:36:06")
    private LocalDateTime sessionStart;

    @Schema(example = "2023-08-15T18:36:06")
    private LocalDateTime sessionStop;

    @Schema(example = "9F-AC-91-10-99-F2")
    private String macAddress;

    @Schema(example = "8164")
    private Integer sessionId;

    @Schema(example = "Switch")
    private String switchName;

    @Schema(example = "port")
    private String postName;

    private DeviceResponseDto device;

    private PortResponseDto port;

    private List<SessionAddressResponseDto> addresses;
}
