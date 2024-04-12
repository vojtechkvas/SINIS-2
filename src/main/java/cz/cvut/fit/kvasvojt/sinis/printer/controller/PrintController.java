package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.printer.business.PrintService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class PrintController extends AbstractModelMapperController<Print, PrintResponseDto, PrintCreateDto> {

    private final PrintService printService;

    PrintController(ModelMapper modelMapper, PrintService printService) {
        super(modelMapper);
        this.printService = printService;
    }

    @GetMapping("/members/{idMember}/prints")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #idMember )")
    Iterable<PrintResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(printService.getByMemberId(idMember, isNotDeleted));
    }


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
