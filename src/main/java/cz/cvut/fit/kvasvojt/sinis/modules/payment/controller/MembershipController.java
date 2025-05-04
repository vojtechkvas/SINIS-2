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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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
    public ResponseEntity<Page<MembershipResponseDto>> getAll(

            @Parameter(description = "Flag to indicate if invalid devices should be filtered out", example = "false")
            @RequestParam(required = false, defaultValue = "true") boolean isValid,

            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(filterParams, pageable);
    }

    @Operation(
            summary = "Get all memberships related to member",
            description = "This endpoint return memberships related to member. Endpoint can filter out deleted memberships."
    )
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @GetMapping("/members/{idMember}/memberships")
    @PreAuthorize("@myAuthorization.canSeeAllMembersAndTheirMembershipsOrIsOwner(authentication, #idMember)")
    public ResponseEntity<Page<MembershipResponseDto>> getAllByMemberId(

            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,

            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<Membership> itemPage = getService().getByMemberIdDeletable(idMember, isNotDeleted, filterParams, pageable);
        Page<MembershipResponseDto> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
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
