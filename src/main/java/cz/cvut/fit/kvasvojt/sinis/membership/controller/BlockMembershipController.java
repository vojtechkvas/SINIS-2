package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.BlockMembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.BlockMembershipGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.BlockMembershipPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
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
public class BlockMembershipController extends AbstractDeleteAndMemberController<BlockMembership, BlockMembershipGetDto, BlockMembershipPostDto> {

    private final BlockMembershipService blockMembershipService;
    private final MemberService memberService;
    private final MembershipTypeService membershipTypeService;

    BlockMembershipController(ModelMapper modelMapper, BlockMembershipService blockMembershipService, MemberService memberService, MembershipTypeService membershipTypeService) {
        super(modelMapper);
        this.blockMembershipService = blockMembershipService;
        this.memberService = memberService;
        this.membershipTypeService = membershipTypeService;
    }


    @Override
    @GetMapping("/members/{memberId}/block-memberships")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public Iterable<BlockMembershipGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/block-memberships")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN')")
    public ResponseEntity<?> create(@Validated @RequestBody BlockMembershipPostDto blockMembershipPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        MembershipType membershipType = this.membershipTypeService.getByMembershipType(blockMembershipPostDto.getMembershipType());

        BlockMembership newBlockMembership = convertToEntity(blockMembershipPostDto, loginMember, membershipType, member);

        newBlockMembership = this.blockMembershipService.create(newBlockMembership);

        return new ResponseEntity<>(convertToDto(newBlockMembership), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-memberships/{blockMembershipId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN')")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long blockMembershipId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, blockMembershipId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<BlockMembership> getService() {
        return blockMembershipService;
    }

    protected BlockMembership convertToEntity(BlockMembershipPostDto blockMembershipPostDto, Member createdBy, MembershipType membershipType, Member member) {
        BlockMembership newBlockMembership = convertToEntity(blockMembershipPostDto);
        newBlockMembership.setCreatedBy(createdBy);
        newBlockMembership.setMembershipType(membershipType);
        newBlockMembership.setMember(member);

        return newBlockMembership;
    }

    @Override
    protected Class<BlockMembership> getEntityClass() {
        return BlockMembership.class;
    }

    @Override
    protected Class<BlockMembershipGetDto> getDtoClass() {
        return BlockMembershipGetDto.class;
    }
}
