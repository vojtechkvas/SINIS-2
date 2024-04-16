package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.printer.business.PrintService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintResponseDto;
import io.swagger.v3.oas.annotations.Operation;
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

@Tag(name = "Printer", description = "Groups all endpoints that are related to printer.")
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
    @GetMapping("/members/{idMember}/prints")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #idMember )")
    public Collection<PrintResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(printService.getByMemberId(idMember, isNotDeleted));
    }

    @Operation(
            summary = "Create print",
            description = "Create print and link it to member."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/prints")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #printCreateDto.getIdMember())")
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
