package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.EmailSinisAliasService;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.exception.EmailIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller.dto.EmailSinisAliasGetDto;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller.dto.EmailSinisAliasPostDto;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmailSinisAliasController extends AbstractDeleteController<EmailSinisAlias, EmailSinisAliasGetDto, EmailSinisAliasPostDto> {

    private final EmailSinisAliasService emailSinisAliasService;
    private final MemberService memberService;

    EmailSinisAliasController(ModelMapper modelMapper, EmailSinisAliasService emailSinisAliasService, MemberService memberService) {
        super(modelMapper);
        this.emailSinisAliasService = emailSinisAliasService;
        this.memberService = memberService;
    }

    @GetMapping("/members/{memberId}/email-aliases")
    List<EmailSinisAliasGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(emailSinisAliasService.readByMemberId(memberId, isDeletionRequested));
    }


    @PostMapping("/members/{memberId}/email-aliases")
    public ResponseEntity<?> create(@Validated @RequestBody EmailSinisAliasPostDto emailSinisAliasPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }


        EmailSinisAlias newEmailSinisAlias = convertToEntity(loginMember, emailSinisAliasPostDto, memberOptional.get());

        try {
            newEmailSinisAlias = this.emailSinisAliasService.create(newEmailSinisAlias);
        } catch (EmailIsAlreadyTaken e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }


        return new ResponseEntity<>(convertToDto(newEmailSinisAlias), HttpStatus.CREATED);
    }

    protected EmailSinisAlias convertToEntity(Member createdBy, EmailSinisAliasPostDto dto, Member member) {
        EmailSinisAlias newEmailSinisAlias = modelMapper.map(dto, getEntityClass());
        newEmailSinisAlias.setCreatedBy(createdBy);
        newEmailSinisAlias.setMember(member);
        return newEmailSinisAlias;
    }


    @Override
    @PatchMapping("/email-aliases/{emailAliasId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long emailAliasId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, emailAliasId, loginMember);
    }

    @Override
    protected AbstractDeleteService<EmailSinisAlias> getService() {
        return emailSinisAliasService;
    }


    @Override
    protected Class<EmailSinisAlias> getEntityClass() {
        return EmailSinisAlias.class;
    }

    @Override
    protected Class<EmailSinisAliasGetDto> getDtoClass() {
        return EmailSinisAliasGetDto.class;
    }
}
