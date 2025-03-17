package cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.business.EmailSinisAliasService;
import cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.dto.EmailSinisAliasCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.dto.EmailSinisAliasResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Email")
@RestController
public class EmailSinisAliasController extends AbstractMemberController<EmailSinisAlias, EmailSinisAliasResponseDto, EmailSinisAliasCreateDto> {

    private final EmailSinisAliasService emailSinisAliasService;

    EmailSinisAliasController(ModelMapper modelMapper, EmailSinisAliasService emailSinisAliasService, MemberService memberService) {
        super(modelMapper, memberService);
        this.emailSinisAliasService = emailSinisAliasService;
    }

    @Operation(summary = "Get all email aliases related to member", description = "This endpoint return email aliases related to member. Endpoint can filter out deleted email aliases.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/email-aliases")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #idMember)")
    public ResponseEntity<Page<EmailSinisAliasResponseDto>> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            Map<String, String> filterParams,
            @RequestParam(required = false, defaultValue = "sort=createdAt,DESC")
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAllByMemberId(idMember, isNotDeleted, filterParams, pageable);
    }

    @Operation(summary = "Create email alias", description = "Create email alias and add it to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Email is already taken.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/email-aliases")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, #emailSinisAliasCreateDto.getIdMember())")
    public ResponseEntity<EmailSinisAliasResponseDto> create(@Validated @RequestBody EmailSinisAliasCreateDto emailSinisAliasCreateDto, @AuthenticationPrincipal Member loginMember) {

        EmailSinisAlias newEmailSinisAlias = convertToEntity(emailSinisAliasCreateDto, loginMember);

        newEmailSinisAlias = this.emailSinisAliasService.create(newEmailSinisAlias);

        return new ResponseEntity<>(convertToDto(newEmailSinisAlias), HttpStatus.CREATED);
    }

    @Operation(summary = "Delete email alias", description = "This endpoint will soft delete email alias. In another words it will fill attributes related to deletion.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/email-aliases/{idEmailSinisAlias}")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @emailSinisAliasService.getEntityById(#idEmailSinisAlias).getMember().getIdMember())")
    public ResponseEntity<EmailSinisAliasResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                               @Parameter(description = "The id of the EmailAlias to delete", example = "{{idEmailSinisAlias}}", required = true) @PathVariable Long idEmailSinisAlias,
                                                               @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idEmailSinisAlias, loginMember);
    }

    @Override
    protected AbstractMemberService<EmailSinisAlias> getService() {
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
