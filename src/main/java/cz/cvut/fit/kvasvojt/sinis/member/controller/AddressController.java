package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.AddressService;
import cz.cvut.fit.kvasvojt.sinis.member.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.AddressResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.AddressCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class AddressController extends AbstractDeleteAndMemberController<Address, AddressResponseDto, AddressCreateDto> {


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
    public Iterable<AddressResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }

    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    @PostMapping("/members/{memberId}/addresses")
    public ResponseEntity<?> create(@Validated @RequestBody AddressCreateDto addressCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Address newAddress = convertToEntity(addressCreateDto, loginMember, memberId);

        newAddress = this.addressService.create(newAddress);

        return new ResponseEntity<>(convertToDto(newAddress), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/addresses/{addressId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long addressId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, addressId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<Address> getService() {
        return addressService;
    }

    protected Address convertToEntity(AddressCreateDto addressCreateDto, Member createdBy, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);
        Country country = this.countryService.getByCountryShort(addressCreateDto.getCountryShort());

        Address newAddress = convertToEntity(addressCreateDto);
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
    protected Class<AddressResponseDto> getDtoClass() {
        return AddressResponseDto.class;
    }
}
