package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Collection;

public abstract class AbstractMemberController<Entity extends RecordableMember, ResponseDto, PostDTO extends MemberCreateDto> extends AbstractDeleteController<Entity, ResponseDto, PostDTO> {


    protected final MemberService memberService;

    public AbstractMemberController(ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper);
        this.memberService = memberService;
    }

    @Parameter(name = "idMember", description = "ID of the Member", example = "{{idMember}}")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    public Collection<ResponseDto> getAllByMemberId(
            //    @Parameter(description = "The ID of the member to delete", example = "{{idMember}}", required = true) @PathVariable Long idMember,
            @PathVariable Long idMember,
            @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false")
            @RequestParam(required = false, defaultValue = "true", name = "isNotDeleted") boolean isNotDeleted) {
        return convertManyToDTO(getService().getByMemberId(idMember, isNotDeleted));
    }

    protected abstract AbstractMemberService<Entity> getService();

    @Override
    protected Entity convertToEntity(PostDTO dto, Member createdBy) {
        Entity entity = super.convertToEntity(dto, createdBy);
        entity.setMember(memberService.getEntityById(dto.getIdMember()));

        return entity;
    }
}
