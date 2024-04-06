package cz.cvut.fit.kvasvojt.sinis.session.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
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

    @NotNull(message = "Session start cannot be blank.")
    private LocalDateTime sessionStart;

    @NotNull(message = "Session stop cannot be blank.")
    private LocalDateTime sessionStop;

    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$",
            message = "Invalid MAC address format.")
    private String macAddress;

    @NotNull(message = "sessionId cannot be blank.")
    @Positive(message = "sessionId must be positive.")
    private Integer sessionId;

    private String switchName;

    private String postName;

    private List<SessionAddressCreateDto> addresses;
}
