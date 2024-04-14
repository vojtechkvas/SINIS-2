package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.BlockAccessService;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.BlockAccess;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.dto.BlockAccessCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.BlockAccessResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class BlockAccessController extends AbstractMemberController<BlockAccess, BlockAccessResponseDto, BlockAccessCreateDto> {

    private final BlockAccessService blockAccessService;
    private final MembershipTypeService membershipTypeService;

    BlockAccessController(ModelMapper modelMapper, BlockAccessService blockAccessService, MemberService memberService, MembershipTypeService membershipTypeService) {
        super(modelMapper, memberService);
        this.blockAccessService = blockAccessService;
        this.membershipTypeService = membershipTypeService;
    }


    @Override
    @GetMapping("/members/{idMember}/block-accesses")
    @PreAuthorize("@memberAuthorization.canSeeAllMembersAndTheirMembershipsOrIsOwner(authentication, #idMember)")
    public Collection<BlockAccessResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }


    @PostMapping("/block-accesses")
    @PreAuthorize("@memberAuthorization.canBlockAccess(authentication, #blockAccessCreateDto)")
    public ResponseEntity<?> create(@Validated @RequestBody BlockAccessCreateDto blockAccessCreateDto, @AuthenticationPrincipal Member loginMember) {

        BlockAccess newBlockAccess = convertToEntity(blockAccessCreateDto, loginMember);

        newBlockAccess = this.blockAccessService.create(newBlockAccess);

        return new ResponseEntity<>(convertToDto(newBlockAccess), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-accesses/{idBlockMembership}")
    @PreAuthorize("@memberAuthorization.isRegistrarOrOwner(authentication, @blockAccessService.getEntityById(#idBlockMembership).getMember().getIdMember() )")
    public ResponseEntity<?> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idBlockMembership, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idBlockMembership, loginMember);
    }

    @Override
    protected AbstractMemberService<BlockAccess> getService() {
        return blockAccessService;
    }

    @Override
    protected BlockAccess convertToEntity(BlockAccessCreateDto blockAccessCreateDto, Member createdBy) {

        BlockAccess newBlockAccess = super.convertToEntity(blockAccessCreateDto, createdBy);
        return newBlockAccess;
    }

    @Override
    protected Class<BlockAccess> getEntityClass() {
        return BlockAccess.class;
    }

    @Override
    protected Class<BlockAccessResponseDto> getDtoClass() {
        return BlockAccessResponseDto.class;
    }
}
