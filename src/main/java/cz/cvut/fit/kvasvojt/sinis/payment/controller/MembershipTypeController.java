package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.MembershipTypeGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.MembershipTypePutDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    ResponseEntity<?> update(@Validated @RequestBody MembershipTypePutDto membershipTypePutDto) {


        MembershipType updateMembershipType = convertToEntityUpdate(membershipTypePutDto);

        this.membershipTypeService.update(updateMembershipType);

        return new ResponseEntity<>(convertToDto(updateMembershipType), HttpStatus.OK);
    }


    private MembershipType convertToEntityUpdate(MembershipTypePutDto membershipTypePutDto) {

        MembershipType membershipType = this.membershipTypeService.getByMembershipType(membershipTypePutDto.getMembershipType());

        modelMapper.map(membershipTypePutDto, membershipType);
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
