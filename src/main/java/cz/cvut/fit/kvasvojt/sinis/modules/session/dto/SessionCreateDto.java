package cz.cvut.fit.kvasvojt.sinis.modules.session.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
public class SessionCreateDto extends RecordableEntityCreateDto {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    @NotNull(message = "Session start cannot be blank.")
    private LocalDateTime sessionStart;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2026-02-18T18:36:06")
    @NotNull(message = "Session stop cannot be blank.")
    private LocalDateTime sessionStop;

    @Schema(example = "{{$randomMACAddress}}")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$", message = "Invalid MAC address format.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String macAddress;

    @Schema(example = "10")
    @NotNull(message = "sessionId cannot be blank.")
    @Positive(message = "sessionId must be positive.")
    private Integer sessionId;

    @Schema(example = "Switch")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String switchName;

    @Schema(example = "port")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String portName;

    private Collection<SessionAddressCreateDto> addresses;

    @Schema(hidden = true)
    @AssertTrue(message = "Start of session must be before end of session.")
    public boolean isStartBeforeEnd() {
        return sessionStart.isBefore(sessionStop);
    }
}
