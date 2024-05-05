package cz.cvut.fit.kvasvojt.sinis.session.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.net.InetAddress;
import java.time.LocalDateTime;


@Data
public class SessionAddressResponseDto {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    private LocalDateTime startAt;


    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-19T18:36:06")
    private LocalDateTime endAt;

    @Schema(example = "1.0.1.1")
    private InetAddress address;
}
