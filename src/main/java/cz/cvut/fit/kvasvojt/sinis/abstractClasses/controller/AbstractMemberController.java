package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.MemberRecord;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberRecordCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

public abstract class AbstractMemberController<Entity extends MemberRecord, ResponseDto, PostDTO extends MemberRecordCreateDto> extends AbstractDeleteController<Entity, ResponseDto, PostDTO> {


    protected final MemberService memberService;

    public AbstractMemberController(ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper);
        this.memberService = memberService;
    }

    public Iterable<ResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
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
