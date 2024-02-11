package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MembershipGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
public class MembershipController extends MyModelMapper<Membership, MembershipGetDto, MembershipGetDto> {

    private final MembershipService membershipService;

    MembershipController(MembershipService membershipService, ModelMapper modelMapper) {
        super(modelMapper);
        this.membershipService = membershipService;
    }

    @GetMapping("/memberships")
    List<MembershipGetDto> getAll() {
        return convertManyToDTO(membershipService.getAll());
    }

    @GetMapping("/members/{memberId}/memberships")
    List<MembershipGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(membershipService.readByMemberId(memberId));
    }

    @Override
    protected Class<Membership> getEntityClass() {
        return Membership.class;
    }

    @Override
    protected Class<MembershipGetDto> getDtoClass() {
        return MembershipGetDto.class;
    }
}
