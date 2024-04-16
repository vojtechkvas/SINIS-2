package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.MembershipTypePutDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.MembershipTypeResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Payment")
@RestController
@Validated
public class MembershipTypeController extends AbstractModelMapperController<MembershipType, MembershipTypeResponseDto, MembershipTypeResponseDto> {

    private final MembershipTypeService membershipTypeService;


    MembershipTypeController(ModelMapper modelMapper, MembershipTypeService membershipTypeService) {
        super(modelMapper);
        this.membershipTypeService = membershipTypeService;
    }

    @Operation(
            summary = "Get all membership types",
            description = "This endpoint return all membership types."
    )
    @GetMapping("/membership-types")
    Iterable<MembershipTypeResponseDto> getAll() {
        return convertManyToDTO(membershipTypeService.getAll());
    }

    @Operation(
            summary = "Update membership type",
            description = "This endpoint update membership type by id."
    )
    @PutMapping("/membership-types")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    ResponseEntity<MembershipTypeResponseDto> update(@Validated @RequestBody MembershipTypePutDto membershipTypePutDto) {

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
    protected Class<MembershipTypeResponseDto> getDtoClass() {
        return MembershipTypeResponseDto.class;
    }
}
