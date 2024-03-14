package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.MembershipResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import org.modelmapper.ModelMapper;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class MembershipController extends MyModelMapper<Membership, MembershipResponseDto, MembershipResponseDto> {

    private final MembershipService membershipService;

    MembershipController(MembershipService membershipService, ModelMapper modelMapper) {
        super(modelMapper);
        this.membershipService = membershipService;
    }

    @GetMapping("/memberships")
    Iterable<MembershipResponseDto> getAll() {
        return convertManyToDTO(membershipService.getAll());
    }


    @GetMapping("/members/{memberId}/memberships")
    Iterable<MembershipResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(membershipService.getByMemberId(memberId, isNotDeleted));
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
