package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentMappingTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMappingCreateDto extends RecordableEntityCreateDto {


    @Schema(example = "10")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @Schema(example = "2")
    @NotNull(message = "idSemester cannot be blank.")
    private Long idSemester;

    @Schema(example = "1")
    @NotNull(message = "idPayment cannot be blank.")
    private Long idPayment;

    @Schema(example = "MEMBERSHIP")
    @NotNull(message = "mappedTo cannot be blank.")
    private PaymentMappingTypeEnum mappedTo;

    private List<MembershipTypeEnum> membershipTypeList;

    @Schema(hidden = true)
    @AssertTrue(message = "If type is equal to MEMBERSHIP than membershipType cannot be empty.")
    public boolean isValidMembershipTypeList() {

        if (mappedTo == PaymentMappingTypeEnum.MEMBERSHIP) {
            return membershipTypeList != null && !membershipTypeList.isEmpty();
        }
        return true;
    }
}
