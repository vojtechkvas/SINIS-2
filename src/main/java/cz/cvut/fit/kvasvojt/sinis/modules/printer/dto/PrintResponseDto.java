package cz.cvut.fit.kvasvojt.sinis.modules.printer.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Collection;

@Data
public class PrintResponseDto {

    @Schema(example = "1")
    private Long idPrint;

    @Schema(example = "true")
    private boolean isBothSides;

    private Collection<ResourceUseResponseDto> resourceUses;

    private TransactionResponseDto transaction;
}
