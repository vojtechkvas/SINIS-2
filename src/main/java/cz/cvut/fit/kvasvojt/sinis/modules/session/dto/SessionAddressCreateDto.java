package cz.cvut.fit.kvasvojt.sinis.modules.session.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.time.LocalDateTime;


@Data
public class SessionAddressCreateDto {


    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    @NotNull(message = "startAt start cannot be blank.")
    private LocalDateTime startAt;


    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-19T18:36:06")
    private LocalDateTime endAt;

    @Schema(example = "1.0.1.1")
    @NotNull(message = "address stop cannot be blank.")
    private InetAddress address;

    @Schema(hidden = true)
    @AssertTrue(message = "address must be valid IPv4 or IPv6.")
    public boolean isAddressValid() {
        return address instanceof Inet4Address || address instanceof Inet6Address;
    }

    @Schema(hidden = true)
    @AssertTrue(message = "Start of address validity must be before end of address validity.")
    public boolean isStartBeforeEnd() {
        if (endAt == null) {
            return true;
        }

        return startAt.isBefore(endAt);
    }
}
