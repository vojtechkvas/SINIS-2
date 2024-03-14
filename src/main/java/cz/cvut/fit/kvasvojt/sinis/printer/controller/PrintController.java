package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.printer.business.PrintService;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.PrintResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class PrintController extends MyModelMapper<Print, PrintResponseDto, PrintCreateDto> {

    private final PrintService printService;
    private final MemberService memberService;

    PrintController(ModelMapper modelMapper, PrintService printService, MemberService memberService) {
        super(modelMapper);
        this.printService = printService;
        this.memberService = memberService;
    }

    @GetMapping("/members/{memberId}/prints")
    Iterable<PrintResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(printService.getByMemberId(memberId, isNotDeleted));
    }


    @PostMapping("/members/{memberId}/prints")
    public ResponseEntity<?> create(@Validated @RequestBody PrintCreateDto printCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        Print newPrint = this.printService.create(loginMember, printCreateDto, member);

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
