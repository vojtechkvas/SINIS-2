package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.BlockMembershipService;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.BlockMembershipResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.BlockMembershipCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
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
public class BlockMembershipController extends AbstractDeleteAndMemberController<BlockMembership, BlockMembershipResponseDto, BlockMembershipCreateDto> {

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
    public Iterable<BlockMembershipResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/block-memberships")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN')")
    public ResponseEntity<?> create(@Validated @RequestBody BlockMembershipCreateDto blockMembershipCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        MembershipType membershipType = this.membershipTypeService.getByMembershipType(blockMembershipCreateDto.getMembershipType());

        BlockMembership newBlockMembership = convertToEntity(blockMembershipCreateDto, loginMember, membershipType, member);

        newBlockMembership = this.blockMembershipService.create(newBlockMembership);

        return new ResponseEntity<>(convertToDto(newBlockMembership), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-memberships/{blockMembershipId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN')")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long blockMembershipId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, blockMembershipId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<BlockMembership> getService() {
        return blockMembershipService;
    }

    protected BlockMembership convertToEntity(BlockMembershipCreateDto blockMembershipCreateDto, Member createdBy, MembershipType membershipType, Member member) {
        BlockMembership newBlockMembership = convertToEntity(blockMembershipCreateDto);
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
    protected Class<BlockMembershipResponseDto> getDtoClass() {
        return BlockMembershipResponseDto.class;
    }
}
