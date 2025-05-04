package cz.cvut.fit.kvasvojt.sinis.modules.session.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.DeviceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.PortResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionResponseDto extends RecordableEntityResponseDto {

    @Schema(example = "1")
    private Long idSession;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    private LocalDateTime sessionStart;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2026-02-18T18:36:06")
    private LocalDateTime sessionStop;

    @Schema(example = "9F-AC-91-10-99-F2")
    private String macAddress;

    @Schema(example = "8164")
    private Integer sessionId;

    @Schema(example = "Switch")
    private String switchName;

    @Schema(example = "port")
    private String portName;

    private DeviceResponseDto device;

    private PortResponseDto port;

    private Collection<SessionAddressResponseDto> addresses;
}
