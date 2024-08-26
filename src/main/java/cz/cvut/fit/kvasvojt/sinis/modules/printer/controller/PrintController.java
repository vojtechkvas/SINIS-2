package cz.cvut.fit.kvasvojt.sinis.modules.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.PrintService;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.PrintResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "Printer")
@RestController
public class PrintController extends AbstractModelMapperController<Print, PrintResponseDto, PrintCreateDto> {

    private final PrintService printService;

    PrintController(ModelMapper modelMapper, PrintService printService) {
        super(modelMapper);
        this.printService = printService;
    }

    @Operation(
            summary = "Get all prints related to member",
            description = "This endpoint return prints related to member. Endpoint can filter out deleted prints."
    )
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMemberLogin}}")
    @GetMapping("/members/{idMember}/prints")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #idMember )")
    public Collection<PrintResponseDto> getAllByMemberId(@PathVariable Long idMember,
                                                         @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false")

                                                         @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(printService.getByMemberId(idMember, isNotDeleted));
    }

    @Operation(
            summary = "Create print",
            description = "Create print and link it to member."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Not enough credit for print.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/prints")
    public ResponseEntity<PrintResponseDto> create(@Validated @RequestBody PrintCreateDto printCreateDto, @AuthenticationPrincipal Member loginMember) {

        Print newPrint = this.printService.create(loginMember, printCreateDto);
        newPrint = printService.getEntityById(newPrint.getId());
        return new ResponseEntity<>(convertToDto(newPrint), HttpStatus.CREATED);
    }


    @Override
    protected Class<Print> getEntityClass() {
        return Print.class;
    }

    @Override
    protected Class<PrintResponseDto> getDtoClass() {
        return PrintResponseDto.class;
    }
}
