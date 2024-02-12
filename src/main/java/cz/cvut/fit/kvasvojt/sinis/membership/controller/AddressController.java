package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AddressGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AddressPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
public class AddressController extends AbstractDeleteController<Address, AddressGetDto, AddressPostDto> {


    private final AddressService addressService;
    private final MemberService memberService;
    private final CountryService countryService;

    AddressController(AddressService addressService, ModelMapper modelMapper, MemberService memberService, CountryService countryService) {
        super(modelMapper);
        this.addressService = addressService;
        this.memberService = memberService;
        this.countryService = countryService;
    }


    @GetMapping("/members/{memberId}/addresses")
    List<AddressGetDto> getAllByMemberId(@PathVariable Long memberId,  @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(addressService.readByMemberId(memberId, isDeletionRequested));
    }


    @PostMapping("/members/{memberId}/addresses")
    public ResponseEntity<?> create(@Validated @RequestBody AddressPostDto addressPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Optional<Country> countryOptional = this.countryService.readByCountryShort(addressPostDto.getCountryShort());

        if (countryOptional.isEmpty()) {
            return new ResponseEntity<>("Short country not found: " + addressPostDto.getCountryShort(), HttpStatus.NOT_FOUND);
        }

        Address newAddress = convertToEntity(addressPostDto, loginMember, countryOptional.get(), memberOptional.get());

        newAddress = this.addressService.create(newAddress);

        return new ResponseEntity<>(convertToDto(newAddress), HttpStatus.CREATED);
    }



    @Override
    @PatchMapping("/addresses/{addressId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long addressId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, addressId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Address> getService() {
        return addressService;
    }

    protected Address convertToEntity(AddressPostDto addressPostDto, Member createdBy, Country country, Member member) {
        Address newAddress = convertToEntity(addressPostDto);
        newAddress.setCreatedBy(createdBy);
        newAddress.setCountry(country);
        newAddress.setMember(member);

        return newAddress;
    }

    @Override
    protected Class<Address> getEntityClass() {
        return Address.class;
    }

    @Override
    protected Class<AddressGetDto> getDtoClass() {
        return AddressGetDto.class;
    }
}
