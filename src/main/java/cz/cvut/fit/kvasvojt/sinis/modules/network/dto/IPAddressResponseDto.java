package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.net.InetAddress;

@Data
public class IPAddressResponseDto {

    @Schema(example = "147.32.110.4")
    private InetAddress ipv4;
}
