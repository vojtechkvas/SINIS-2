package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import lombok.Data;

@Data
public class MembershipTypeResponseDto {

    private MembershipTypeEnum membershipType;

    private String description;

    private Integer price;
}
