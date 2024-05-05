package cz.cvut.fit.kvasvojt.sinis.network.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockDeviceCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "2")
    @Positive(message = "idDevice must be a positive integer.")
    @NotNull(message = "idDevice cannot be blank.")
    private Long idDevice;

    @Schema(example = "Stop using torrents.")
    @NotBlank(message = "Message for block member cannot be blank.")
    private String messageForBlockMember;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2026-08-15T18:36:06")
    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;

    @Schema(hidden = true)
    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.isAfter(LocalDateTime.now());
    }

}
