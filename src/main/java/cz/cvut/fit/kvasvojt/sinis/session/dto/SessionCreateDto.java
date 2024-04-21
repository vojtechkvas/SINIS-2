package cz.cvut.fit.kvasvojt.sinis.session.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "2024-08-15T18:36:06")
    @NotNull(message = "Session start cannot be blank.")
    private LocalDateTime sessionStart;

    @Schema(example = "2024-08-15T18:36:06")
    @NotNull(message = "Session stop cannot be blank.")
    private LocalDateTime sessionStop;

    @Schema(example = "9F-AC-91-10-99-F2")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$", message = "Invalid MAC address format.")
    private String macAddress;

    @Schema(example = "8{{sessionId}}")
    @NotNull(message = "sessionId cannot be blank.")
    @Positive(message = "sessionId must be positive.")
    private Integer sessionId;

    @Schema(example = "Switch")
    private String switchName;

    @Schema(example = "port")
    private String postName;

    private List<SessionAddressCreateDto> addresses;
}
