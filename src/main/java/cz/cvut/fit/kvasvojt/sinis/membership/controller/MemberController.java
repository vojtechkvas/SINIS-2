package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.ChangePasswordPatchDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@Validated
public class MemberController extends AbstractController<Member, MemberGetDto, MemberPostDto> {

    private final MemberService memberService;
    private final PasswordEncoder passwordEncoder;
    private final CountryService countryService;

    MemberController(MemberService memberService, ModelMapper modelMapper, PasswordEncoder passwordEncoder, CountryService countryService) {
        super(modelMapper);
        this.memberService = memberService;
        this.passwordEncoder = passwordEncoder;
        this.countryService = countryService;
    }

    @GetMapping("/members")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_GOD_ADMIN')")
    List<MemberGetDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isIdentityCheck,
                              @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested
    ) {
        return convertManyToDTO(memberService.getAllMembersIdentityCheckAndDeletionCheck(isIdentityCheck, isDeletionRequested));
    }

    @GetMapping("/members/{memberId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    ResponseEntity<?> getById(@PathVariable Long memberId) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(convertToDto(memberOptional.get()), HttpStatus.OK);
    }

    @PostMapping("/members")
    public ResponseEntity<?> create(@Validated @RequestBody MemberPostDto newMemberDto, @AuthenticationPrincipal Member loginMember) {
        if (memberService.existsByActiveMail(newMemberDto.getActiveMail())) {
            return new ResponseEntity<>("Email is already taken!", HttpStatus.CONFLICT);
        }

        Optional<Country> countryOptional = this.countryService.readByCountryShort(newMemberDto.getCountryShort());

        if (countryOptional.isEmpty()) {
            return new ResponseEntity<>("Short country not found: " + newMemberDto.getCountryShort(), HttpStatus.NOT_FOUND);
        }

        Member newMember = convertToEntity(newMemberDto, countryOptional.get());

        if (newMemberDto.getIdentityCheck()) {

            if (loginMember != null) {
                Set<Role> roles = loginMember.getRoles();

                Set<RoleTypeEnum> roleTypes = roles.stream()
                        .map(Role::getType)
                        .collect(Collectors.toSet());

                if (roleTypes.contains(RoleTypeEnum.REGISTRAR) || roleTypes.contains(RoleTypeEnum.GOD_ADMIN)) {
                    newMember = convertToEntity(newMemberDto, loginMember, countryOptional.get());

                } else {
                    return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not have rights for identityCheck.");
                }
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("You are not log in.");
            }
        }

        try {
            newMember = this.memberService.create(newMember);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exist.");
        }

        return new ResponseEntity<>(convertToDto(newMember), HttpStatus.CREATED);
    }

    @PatchMapping("/members/{membersId}")
    public ResponseEntity<?> deletionRequest(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long membersId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> membersOptional = this.memberService.getById(membersId);

        if (membersOptional.isEmpty()) {
            return new ResponseEntity<>("Member member not found with ID: " + membersId, HttpStatus.NOT_FOUND);
        }

        Member updateMember = membersOptional.get();
        try {
            updateMember = this.memberService.deleteRequest(loginMember, deletedPostDto.getDeletedComment(), updateMember);
        } catch (EntityAlreadyDeletedException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(updateMember), HttpStatus.OK);
    }

    @PatchMapping("/members/{membersId}/passwords")
    public ResponseEntity<?> changePassword(@Validated @RequestBody ChangePasswordPatchDto changePasswordPatchDto, @PathVariable Long membersId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(membersId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Block membership not found with ID: " + membersId, HttpStatus.NOT_FOUND);
        }

        Member updateMember = memberOptional.get();
        try {
            updateMember = this.memberService.changePassword(changePasswordPatchDto.getOldPassword(), changePasswordPatchDto.getNewPassword(), updateMember);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(updateMember), HttpStatus.OK);
    }

    @PutMapping("/members/{membersId}")
    public ResponseEntity<?> update(@Validated @RequestBody MemberPostDto newMemberDto, @PathVariable Long membersId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(membersId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Block membership not found with ID: " + membersId, HttpStatus.NOT_FOUND);
        }

        if (memberService.existsByActiveMail(newMemberDto.getActiveMail()) && !memberOptional.get().getActiveMail().equals(newMemberDto.getActiveMail())) {
            return new ResponseEntity<>("Email is already taken!", HttpStatus.CONFLICT);
        }

        Optional<Country> countryOptional = this.countryService.readByCountryShort(newMemberDto.getCountryShort());

        if (countryOptional.isEmpty()) {
            return new ResponseEntity<>("Short country not found: " + newMemberDto.getCountryShort(), HttpStatus.NOT_FOUND);
        }

        Member newMember = convertToEntityUpdate(memberOptional.get(), newMemberDto, countryOptional.get());

        if (newMemberDto.getIdentityCheck()) {

            if (loginMember != null) {
                Set<Role> roles = loginMember.getRoles();

                Set<RoleTypeEnum> roleTypes = roles.stream()
                        .map(Role::getType)
                        .collect(Collectors.toSet());

                if (roleTypes.contains(RoleTypeEnum.REGISTRAR) || roleTypes.contains(RoleTypeEnum.GOD_ADMIN)) {
                    newMember = convertToEntityUpdate(memberOptional.get(), newMemberDto, loginMember, countryOptional.get());

                } else {
                    return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not have rights for identityCheck.");
                }
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("You are not log in.");
            }
        }

        try {
            newMember = this.memberService.update(newMember);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exist.");
        }

        return new ResponseEntity<>(convertToDto(newMember), HttpStatus.CREATED);
    }


    private Member convertToEntity(MemberPostDto memberPostDto, Member identityCheckBy, Country country) {
        Member member = convertToEntity(memberPostDto, country);
        member.setIdentityCheckBy(identityCheckBy);
        return member;
    }


    private Member convertToEntity(MemberPostDto memberPostDto, Country country) {
        Member member = modelMapper.map(memberPostDto, Member.class);
        member.setPassword(passwordEncoder.encode(memberPostDto.getPassword()));
        member.setCountry(country);
        return member;
    }

    private Member convertToEntityUpdate(Member member, MemberPostDto memberPostDto, Member identityCheckBy, Country country) {
        Member newMember = convertToEntityUpdate(member, memberPostDto, country);
        newMember.setIdentityCheckBy(identityCheckBy);
        return newMember;
    }

    private Member convertToEntityUpdate(Member member, MemberPostDto memberPostDto, Country country) {
        modelMapper.map(memberPostDto, member);

        if (memberPostDto.getPassword() != null) {
            member.setPassword(passwordEncoder.encode(memberPostDto.getPassword()));
        }

        member.setCountry(country);
        return member;
    }


    @Override
    protected Class<Member> getEntityClass() {
        return Member.class;
    }

    @Override
    protected Class<MemberGetDto> getDtoClass() {
        return MemberGetDto.class;
    }

    @Override
    protected AbstractService<Member> getService() {
        return memberService;
    }
}
