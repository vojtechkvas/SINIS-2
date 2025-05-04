package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractRecordableEntityController;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.MembershipResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "Payment")
@RestController
@Validated
public class MembershipController extends AbstractRecordableEntityController<Membership, MembershipResponseDto, MembershipResponseDto> {

    private final MembershipService membershipService;

    MembershipController(MembershipService membershipService, ModelMapper modelMapper) {
        super(modelMapper);
        this.membershipService = membershipService;
    }

    @Operation(
            summary = "Get all memberships",
            description = "This endpoint return memberships. Endpoint can filter out deleted memberships."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/memberships")
    @PreAuthorize("@myAuthorization.canSeeAllMembersAndTheirMemberships(authentication)")
    public Collection<MembershipResponseDto> getAll() {

        //  return super.getAll();
        return convertManyToDTO(membershipService.getAll());
    }

    @Operation(
            summary = "Get all memberships related to member",
            description = "This endpoint return memberships related to member. Endpoint can filter out deleted memberships."
    )
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @GetMapping("/members/{idMember}/memberships")
    @PreAuthorize("@myAuthorization.canSeeAllMembersAndTheirMembershipsOrIsOwner(authentication, #idMember)")
    public Collection<MembershipResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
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

    @Override
    protected AbstractRecordableEntityService<Membership> getService() {
        return membershipService;
    }
}
