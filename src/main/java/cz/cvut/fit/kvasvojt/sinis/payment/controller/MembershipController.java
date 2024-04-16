package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.MembershipResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Payment")
@RestController
@Validated
public class MembershipController extends AbstractModelMapperController<Membership, MembershipResponseDto, MembershipResponseDto> {

    private final MembershipService membershipService;

    MembershipController(MembershipService membershipService, ModelMapper modelMapper) {
        super(modelMapper);
        this.membershipService = membershipService;
    }

    @Operation(
            summary = "Get all memberships",
            description = "This endpoint return memberships. Endpoint can filter out deleted memberships."
    )
    @GetMapping("/memberships")
    @PreAuthorize("@myAuthorization.canSeeAllMembersAndTheirMemberships(authentication)")
    Iterable<MembershipResponseDto> getAll() {
        return convertManyToDTO(membershipService.getAll());
    }

    @Operation(
            summary = "Get all memberships related to member",
            description = "This endpoint return memberships related to member. Endpoint can filter out deleted memberships."
    )
    @GetMapping("/members/{idMember}/memberships")
    @PreAuthorize("@myAuthorization.canSeeAllMembersAndTheirMembershipsOrIsOwner(authentication, #idMember)")
    Iterable<MembershipResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(membershipService.getByMemberId(idMember, isNotDeleted));
    }


    @Override
    protected Class<Membership> getEntityClass() {
        return Membership.class;
    }

    @Override
    protected Class<MembershipResponseDto> getDtoClass() {
        return MembershipResponseDto.class;
    }
}
