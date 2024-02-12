package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import lombok.Data;

@Data
public class MembershipTypeGetDto {

    private MembershipTypeEnum membershipType;

    private String description;

    private Integer price;
}
