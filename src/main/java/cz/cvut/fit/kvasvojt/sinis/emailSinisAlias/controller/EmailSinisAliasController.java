package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.EmailSinisAliasService;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.dto.EmailSinisAliasCreateDto;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.dto.EmailSinisAliasResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmailSinisAliasController extends AbstractDeleteAndMemberController<EmailSinisAlias, EmailSinisAliasResponseDto, EmailSinisAliasCreateDto> {

    private final EmailSinisAliasService emailSinisAliasService;

    EmailSinisAliasController(ModelMapper modelMapper, EmailSinisAliasService emailSinisAliasService, MemberService memberService) {
        super(modelMapper, memberService);
        this.emailSinisAliasService = emailSinisAliasService;
    }

    @Override
    @GetMapping("/members/{idMember}/email-aliases")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #idMember)")
    public Iterable<EmailSinisAliasResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }


    @PostMapping("/email-aliases")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #emailSinisAliasCreateDto.getIdMember())")
    public ResponseEntity<?> create(@Validated @RequestBody EmailSinisAliasCreateDto emailSinisAliasCreateDto, @AuthenticationPrincipal Member loginMember) {

        EmailSinisAlias newEmailSinisAlias = convertToEntity(emailSinisAliasCreateDto, loginMember);

        newEmailSinisAlias = this.emailSinisAliasService.create(newEmailSinisAlias);

        return new ResponseEntity<>(convertToDto(newEmailSinisAlias), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/email-aliases/{idEmailAlias}")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @emailSinisAliasService.getEntityById(#idEmailAlias).getMember().getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long idEmailAlias, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, idEmailAlias, loginMember);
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
