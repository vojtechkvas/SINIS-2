package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class MembershipTypeResponseDto {

    @Schema(example = "BASIC_MEMBERSHIP")
    private MembershipTypeEnum membershipTypeEnum;

    @Schema(example = "Členství v klubu Sincoolka. Možnost volit a být volen do Představenstva. Možnost půjčovat si majetek klubu k tomu určený. Připojení do akademické sítě. Možnost využití kolejní tiskárny.")
    private String description;

    @Schema(example = "1000")
    private Integer price;
}
