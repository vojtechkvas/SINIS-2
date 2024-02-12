package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MembershipTypePutDto {

    @NotNull(message = "Membership type cannot be blank")
    private MembershipTypeEnum membershipType;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @Positive(message = "Price must be a positive integer.")
    private Integer price;
}
