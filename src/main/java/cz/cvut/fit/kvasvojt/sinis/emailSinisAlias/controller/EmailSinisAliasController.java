package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.EmailSinisAliasService;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller.dto.EmailSinisAliasResponseDto;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller.dto.EmailSinisAliasCreateDto;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmailSinisAliasController extends AbstractDeleteAndMemberController<EmailSinisAlias, EmailSinisAliasResponseDto, EmailSinisAliasCreateDto> {

    private final EmailSinisAliasService emailSinisAliasService;
    private final MemberService memberService;

    EmailSinisAliasController(ModelMapper modelMapper, EmailSinisAliasService emailSinisAliasService, MemberService memberService) {
        super(modelMapper);
        this.emailSinisAliasService = emailSinisAliasService;
        this.memberService = memberService;
    }

    @Override
    @GetMapping("/members/{memberId}/email-aliases")
    public Iterable<EmailSinisAliasResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/email-aliases")
    public ResponseEntity<?> create(@Validated @RequestBody EmailSinisAliasCreateDto emailSinisAliasCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        EmailSinisAlias newEmailSinisAlias = convertToEntity(loginMember, emailSinisAliasCreateDto, member);

        newEmailSinisAlias = this.emailSinisAliasService.create(newEmailSinisAlias);

        return new ResponseEntity<>(convertToDto(newEmailSinisAlias), HttpStatus.CREATED);
    }

    protected EmailSinisAlias convertToEntity(Member createdBy, EmailSinisAliasCreateDto dto, Member member) {
        EmailSinisAlias newEmailSinisAlias = modelMapper.map(dto, getEntityClass());
        newEmailSinisAlias.setCreatedBy(createdBy);
        newEmailSinisAlias.setMember(member);
        return newEmailSinisAlias;
    }


    @Override
    @PatchMapping("/email-aliases/{emailAliasId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long emailAliasId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, emailAliasId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<EmailSinisAlias> getService() {
        return emailSinisAliasService;
    }


    @Override
    protected Class<EmailSinisAlias> getEntityClass() {
        return EmailSinisAlias.class;
    }

    @Override
    protected Class<EmailSinisAliasResponseDto> getDtoClass() {
        return EmailSinisAliasResponseDto.class;
    }
}
