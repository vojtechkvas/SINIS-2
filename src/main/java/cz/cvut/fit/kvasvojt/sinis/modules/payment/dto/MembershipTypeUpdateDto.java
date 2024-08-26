package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MembershipTypeUpdateDto {

    @Schema(example = "BASIC_MEMBERSHIP")
    @NotNull(message = "membershipTypeEnum type cannot be blank")
    private MembershipTypeEnum membershipTypeEnum;

    @Schema(example = "Členství v klubu Sincoolka. Možnost volit a být volen do Představenstva. Možnost půjčovat si majetek klubu k tomu určený. Připojení do akademické sítě. Možnost využití kolejní tiskárny.")
    @NotBlank(message = "Description cannot be blank")
    private String description;

    @Schema(example = "1000")
    @Positive(message = "Price must be a positive integer.")
    private Integer price;
}
