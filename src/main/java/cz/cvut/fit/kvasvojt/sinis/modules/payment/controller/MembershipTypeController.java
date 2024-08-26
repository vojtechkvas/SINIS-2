package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.MembershipTypeResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.MembershipTypeUpdateDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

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
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/membership-types")
    public Collection<MembershipTypeResponseDto> getAll() {
        return convertManyToDTO(membershipTypeService.getAll());
    }

    @Operation(
            summary = "Update membership type",
            description = "This endpoint update membership type by id."
    )
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/membership-types")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    ResponseEntity<MembershipTypeResponseDto> update(@Validated @RequestBody MembershipTypeUpdateDto membershipTypeUpdateDto) {

        MembershipType updateMembershipType = convertToEntityUpdate(membershipTypeUpdateDto);
        this.membershipTypeService.update(updateMembershipType);

        return new ResponseEntity<>(convertToDto(updateMembershipType), HttpStatus.OK);
    }


    private MembershipType convertToEntityUpdate(MembershipTypeUpdateDto membershipTypeUpdateDto) {

        MembershipType membershipType = this.membershipTypeService.getByMembershipType(membershipTypeUpdateDto.getMembershipTypeEnum());

        modelMapper.map(membershipTypeUpdateDto, membershipType);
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
