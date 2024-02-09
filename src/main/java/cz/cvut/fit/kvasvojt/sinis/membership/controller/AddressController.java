package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AddressGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AddressPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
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


    @GetMapping("/members/{memberId}/address")
    List<AddressGetDto> getAllByMemberId(@PathVariable Long memberId) {
        return convertManyToDTO(addressService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/address")
    public ResponseEntity<?> create(@Validated @RequestBody AddressPostDto addressPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Optional<Country> countryOptional = this.countryService.readByCountryShort(addressPostDto.getCountryShort());

        if (countryOptional.isEmpty()) {
            return new ResponseEntity<>("Short country not found: " + addressPostDto.getCountryShort(), HttpStatus.NOT_FOUND);
        }

        Address newAdress = convertToEntity(addressPostDto, loginMember, countryOptional.get(), memberOptional.get());

         newAdress = this.addressService.create(newAdress);

        return new ResponseEntity<>(convertToDto(newAdress), HttpStatus.CREATED);
    }



    @Override
    @PatchMapping("/address/{addressId}")
    public ResponseEntity<?> deletion(DeletedPostDto deletedPostDto, Long addressId, Member loginMember) {
        return super.deletion(deletedPostDto, addressId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Address> getService() {
        return addressService;
    }

    protected Address convertToEntity(AddressPostDto addressPostDto, Member createdBy, Country country, Member member) {
        Address newAdress = convertToEntity(addressPostDto);
        newAdress.setCreatedBy(createdBy);
        newAdress.setCountry(country);
        newAdress.setMember(member);

        return newAdress;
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
