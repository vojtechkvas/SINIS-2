package cz.cvut.fit.kvasvojt.sinis.session.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.net.InetAddress;
import java.time.LocalDateTime;


@Data
public class SessionAddressResponseDto {

    @Schema(example = "2025-02-18T18:36:06")
    private LocalDateTime startAt;

    @Schema(example = "2025-04-18T18:36:06")
    private LocalDateTime endAt;

    @Schema(example = "1.0.1.1")
    private InetAddress address;
}
