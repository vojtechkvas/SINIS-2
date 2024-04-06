package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockDeviceCreateDto extends RecordableEntityCreateDto {

    @Positive(message = "idDevice must be a positive integer.")
    @NotNull(message = "idDevice cannot be blank.")
    private Long idDevice;

    @NotBlank(message = "Message for block member cannot be blank.")
    private String messageForBlockMember;

    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;

    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.isAfter(LocalDateTime.now());
    }

}
