package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeletedAndMember;
import org.modelmapper.ModelMapper;

public abstract class AbstractDeleteAndMemberController<Entity extends CreatedDeletedAndMember, GetDto, PostDTO> extends AbstractDeleteController<Entity, GetDto, PostDTO> {

    public AbstractDeleteAndMemberController(ModelMapper modelMapper) {
        super(modelMapper);
    }
/*
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {
        Entity updateEntity = getService().getEntityById(id);

        updateEntity = getService().delete(loginMember, deletedPostDto.getDeletedComment(), updateEntity);

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }

    protected Entity convertToEntity(PostDTO dto, Member member) {
        Entity entity = convertToEntity(dto);
        entity.setCreatedBy(member);

        return entity;
    }
*/



    protected abstract AbstractDeletedAndMemberService<Entity> getService();
}
