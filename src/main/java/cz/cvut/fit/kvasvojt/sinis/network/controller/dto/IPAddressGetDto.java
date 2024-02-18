package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import lombok.Data;

import java.net.InetAddress;

@Data
public class IPAddressGetDto {

    private InetAddress ipv4;
}
