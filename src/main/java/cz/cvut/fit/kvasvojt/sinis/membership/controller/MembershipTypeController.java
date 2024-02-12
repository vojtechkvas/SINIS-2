package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MembershipTypeGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Validated
public class MembershipTypeController extends MyModelMapper<MembershipType, MembershipTypeGetDto, MembershipTypeGetDto> {

    private final MembershipTypeService membershipTypeService;


    MembershipTypeController(ModelMapper modelMapper, MembershipTypeService membershipTypeService) {
        super(modelMapper);
        this.membershipTypeService = membershipTypeService;
    }

    @GetMapping("/membership-types")
    List<MembershipTypeGetDto> getAll() {
        return convertManyToDTO(membershipTypeService.getAll());
    }


    @PutMapping("/membership-types")
    ResponseEntity<?> update(@Validated @RequestBody MembershipTypeGetDto newMembershipTypeGetDto) {

        Optional<MembershipType> membershipType = this.membershipTypeService.readByMembershipType(newMembershipTypeGetDto.getMembershipType());

        if (membershipType.isEmpty()) {
            return new ResponseEntity<>("Membership type not found with: " + newMembershipTypeGetDto.getMembershipType(), HttpStatus.NOT_FOUND);
        }

        MembershipType updateMembershipType = convertToEntityUpdate(membershipType.get(), newMembershipTypeGetDto);


        this.membershipTypeService.update(updateMembershipType);

        return new ResponseEntity<>(convertToDto(updateMembershipType), HttpStatus.OK);
    }


    private MembershipType convertToEntityUpdate(MembershipType membershipType, MembershipTypeGetDto newMembershipTypeGetDto) {
        //   modelMapper.map(memberPostDto, member);
        modelMapper.map(newMembershipTypeGetDto, membershipType);
        return membershipType;
    }


    @Override
    protected Class<MembershipType> getEntityClass() {
        return MembershipType.class;
    }

    @Override
    protected Class<MembershipTypeGetDto> getDtoClass() {
        return MembershipTypeGetDto.class;
    }
}
