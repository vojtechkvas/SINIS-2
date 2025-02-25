package cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

public abstract class AbstractMemberController<E extends RecordableMember, R, P extends MemberCreateDto> extends AbstractDeleteController<E, R, P> {


    protected final MemberService memberService;

    protected AbstractMemberController(ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper);
        this.memberService = memberService;
    }

    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    protected ResponseEntity<Page<R>> getAllByMemberId(
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.ASC)
            Pageable pageable,
            @PathVariable Long idMember,
            @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false")
            @RequestParam(required = false, defaultValue = "true", name = "isNotDeleted") boolean isNotDeleted) {

        Page<E> itemPage = getService().getByMemberId(pageable, idMember, isNotDeleted);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);


    }

    protected abstract AbstractMemberService<E> getService();

    @Override
    protected E convertToEntity(P dto, Member createdBy) {
        E entity = super.convertToEntity(dto, createdBy);
        entity.setMember(memberService.getEntityById(dto.getIdMember()));

        return entity;
    }
}
