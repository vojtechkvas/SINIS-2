package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.CreatedDeletedAndMember;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedAndMemberCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

public abstract class AbstractDeleteAndMemberController<Entity extends CreatedDeletedAndMember, ResponseDto, PostDTO extends CreatedAndMemberCreateDto> extends AbstractDeleteController<Entity, ResponseDto, PostDTO> {


    protected final MemberService memberService;

    public AbstractDeleteAndMemberController(ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper);
        this.memberService = memberService;
    }

    public Iterable<ResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(getService().getByMemberId(idMember, isNotDeleted));
    }

    protected abstract AbstractDeletedAndMemberService<Entity> getService();

    @Override
    protected Entity convertToEntity(PostDTO dto, Member createdBy) {
        Entity entity = super.convertToEntity(dto, createdBy);
        entity.setMember(memberService.getEntityById(dto.getIdMember()));

        return entity;
    }
}
