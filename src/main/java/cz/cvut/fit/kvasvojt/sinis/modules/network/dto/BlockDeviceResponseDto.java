package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockDeviceResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "55")
    private Long idBlockDevice;

    @Schema(example = "Stop using torrents.")
    private String messageForBlockMember;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2026-08-15T18:36:06")
    private LocalDateTime blockedEnd;

    private DeviceResponseDto device;
}
