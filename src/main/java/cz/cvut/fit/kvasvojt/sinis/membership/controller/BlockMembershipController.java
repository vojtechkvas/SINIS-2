package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.*;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class BlockMembershipController extends AbstractDeleteController<BlockMembership, BlockMembershipGetDto, BlockMembershipPostDto> {

    private final BlockMembershipService blockMembershipService;
    private final MemberService memberService;
    private final MembershipTypeService membershipTypeService;
    private final CountryService countryService;

    BlockMembershipController(ModelMapper modelMapper, BlockMembershipService blockMembershipService, MemberService memberService, MembershipTypeService membershipTypeService, CountryService countryService) {
        super(modelMapper);
        this.blockMembershipService = blockMembershipService;
        this.memberService = memberService;
        this.membershipTypeService = membershipTypeService;
        this.countryService = countryService;
    }


    @GetMapping("/members/{memberId}/block-memberships")
    List<BlockMembershipGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(blockMembershipService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/block-memberships")
    public ResponseEntity<?> create(@Validated @RequestBody BlockMembershipPostDto blockMembershipPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {


        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Optional<MembershipType> membershipTypeOptional = this.membershipTypeService.readByMembershipType(blockMembershipPostDto.getMembershipType());

        if (membershipTypeOptional.isEmpty()) {
            return new ResponseEntity<>("MembershipType not found: " + blockMembershipPostDto.getMembershipType(), HttpStatus.NOT_FOUND);
        }

        BlockMembership newBlockMembership = convertToEntity(blockMembershipPostDto, loginMember, membershipTypeOptional.get(), memberOptional.get());

        newBlockMembership = this.blockMembershipService.create(newBlockMembership);

        return new ResponseEntity<>(convertToDto(newBlockMembership), HttpStatus.CREATED);
    }




    @Override
    @PatchMapping("/block-memberships/{blockMembershipId}")
    public ResponseEntity<?> deletion(DeletedPostDto deletedPostDto, Long blockMembershipId, Member loginMember) {
        return super.deletion(deletedPostDto, blockMembershipId, loginMember);
    }

    @Override
    protected AbstractDeleteService<BlockMembership> getService() {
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
