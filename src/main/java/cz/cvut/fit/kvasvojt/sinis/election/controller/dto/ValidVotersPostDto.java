package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ValidVotersTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ValidVotersPostDto extends CreatedPostDto {

    @NotNull(message = "Membership type cannot be blank.")
    private MembershipTypeEnum membershipType;

    @NotBlank(message = "Message for block member cannot be blank.")
    private String messageForBlockMember;

    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;



    @NotNull(message = "name cannot be blank.")
    private ValidVotersTypeEnum name;

    @NotNull(message = "description cannot be blank.")
    private String description;

    @Positive(message = "minPercentage cannot be negative.")
    private Double minPercentage;
}
