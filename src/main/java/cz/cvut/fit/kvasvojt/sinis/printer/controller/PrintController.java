package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.printer.business.PrintService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class PrintController extends MyModelMapper<Print, PrintResponseDto, PrintCreateDto> {

    private final PrintService printService;

    PrintController(ModelMapper modelMapper, PrintService printService) {
        super(modelMapper);
        this.printService = printService;
    }

    @GetMapping("/members/{idMember}/prints")
    Iterable<PrintResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(printService.getByMemberId(idMember, isNotDeleted));
    }


    @PostMapping("/prints")
    public ResponseEntity<?> create(@Validated @RequestBody PrintCreateDto printCreateDto, @AuthenticationPrincipal Member loginMember) {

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
