package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.BlockMembershipService;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.dto.BlockMembershipRecordCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.BlockMembershipResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class BlockMembershipController extends AbstractMemberController<BlockMembership, BlockMembershipResponseDto, BlockMembershipRecordCreateDto> {

    private final BlockMembershipService blockMembershipService;
    private final MembershipTypeService membershipTypeService;

    BlockMembershipController(ModelMapper modelMapper, BlockMembershipService blockMembershipService, MemberService memberService, MembershipTypeService membershipTypeService) {
        super(modelMapper, memberService);
        this.blockMembershipService = blockMembershipService;
        this.membershipTypeService = membershipTypeService;
    }


    @Override
    @GetMapping("/members/{idMember}/block-memberships")
    @PreAuthorize("@memberAuthorization.canSeeAllMembersAndTheirMembershipsOrIsOwner(authentication, #idMember)")
    public Iterable<BlockMembershipResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }


    @PostMapping("/block-memberships")
    @PreAuthorize("@memberAuthorization.canBlockMembership(authentication, #blockMembershipCreateDto)")
    public ResponseEntity<?> create(@Validated @RequestBody BlockMembershipRecordCreateDto blockMembershipCreateDto, @AuthenticationPrincipal Member loginMember) {

        BlockMembership newBlockMembership = convertToEntity(blockMembershipCreateDto, loginMember);

        newBlockMembership = this.blockMembershipService.create(newBlockMembership);

        return new ResponseEntity<>(convertToDto(newBlockMembership), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-memberships/{idBlockMembership}")
    @PreAuthorize("@memberAuthorization.isRegistrarOrOwner(authentication, @blockMembershipService.getEntityById(#idBlockMembership).getMember().getIdMember() )")
    public ResponseEntity<?> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idBlockMembership, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idBlockMembership, loginMember);
    }

    @Override
    protected AbstractMemberService<BlockMembership> getService() {
        return blockMembershipService;
    }

    @Override
    protected BlockMembership convertToEntity(BlockMembershipRecordCreateDto blockMembershipCreateDto, Member createdBy) {
        MembershipType membershipType = this.membershipTypeService.getByMembershipType(blockMembershipCreateDto.getMembershipType());

        BlockMembership newBlockMembership = super.convertToEntity(blockMembershipCreateDto, createdBy);
        newBlockMembership.setMembershipType(membershipType);

        return newBlockMembership;
    }

    @Override
    protected Class<BlockMembership> getEntityClass() {
        return BlockMembership.class;
    }

    @Override
    protected Class<BlockMembershipResponseDto> getDtoClass() {
        return BlockMembershipResponseDto.class;
    }
}
