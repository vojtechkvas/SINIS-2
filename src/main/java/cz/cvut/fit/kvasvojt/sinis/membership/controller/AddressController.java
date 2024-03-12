package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AddressService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AddressGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AddressPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class AddressController extends AbstractDeleteAndMemberController<Address, AddressGetDto, AddressPostDto> {


    private final AddressService addressService;
    private final MemberService memberService;
    private final CountryService countryService;

    AddressController(AddressService addressService, ModelMapper modelMapper, MemberService memberService, CountryService countryService) {
        super(modelMapper);
        this.addressService = addressService;
        this.memberService = memberService;
        this.countryService = countryService;
    }

    @Override
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    @GetMapping("/members/{memberId}/addresses")
    public Iterable<AddressGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }

    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    @PostMapping("/members/{memberId}/addresses")
    public ResponseEntity<?> create(@Validated @RequestBody AddressPostDto addressPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Address newAddress = convertToEntity(addressPostDto, loginMember, memberId);

        newAddress = this.addressService.create(newAddress);

        return new ResponseEntity<>(convertToDto(newAddress), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/addresses/{addressId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long addressId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, addressId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<Address> getService() {
        return addressService;
    }

    protected Address convertToEntity(AddressPostDto addressPostDto, Member createdBy, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);
        Country country = this.countryService.getByCountryShort(addressPostDto.getCountryShort());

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
