package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeletedAndMember;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public abstract class AbstractDeleteAndMemberController<Entity extends CreatedDeletedAndMember, ResponseDto, PostDTO> extends AbstractDeleteController<Entity, ResponseDto, PostDTO> {

    public AbstractDeleteAndMemberController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    public Iterable<ResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(getService().getByMemberId(memberId, isNotDeleted));
    }

    protected abstract AbstractDeletedAndMemberService<Entity> getService();
}
