package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.ChangePasswordPatchDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberPutDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyAuthenticationException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@Validated
public class MemberController extends MyModelMapper<Member, MemberResponseDto, MemberCreateDto> {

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
    @PreAuthorize("hasRole('ROLE_NET_ADMIN')")
    Iterable<MemberResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isIdentityCheck,
                              @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested
    ) {
        return convertManyToDTO(memberService.getAllMembersIdentityCheckAndDeletionCheck(isIdentityCheck, isDeletionRequested));
    }

    @GetMapping("/members/{memberId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    ResponseEntity<MemberResponseDto> getById(@PathVariable Long memberId) {
        Member member = this.memberService.getEntityById(memberId);

        return new ResponseEntity<>(convertToDto(member), HttpStatus.OK);
    }

    @PostMapping("/members")
    public ResponseEntity<?> create(@Validated @RequestBody MemberCreateDto newMemberDto, @AuthenticationPrincipal Member loginMember) {

        Member newMember = convertToEntity(newMemberDto);

        if (newMemberDto.getIdentityCheck()) {

            if (loginMember != null) {

                if (loginMember.hasRole(RoleTypeEnum.ROLE_REGISTRAR) || loginMember.hasRole(RoleTypeEnum.ROLE_NET_ADMIN)) {
                    newMember = convertToEntity(newMemberDto, loginMember);
                } else {
                    throw new AccessDeniedException("You do not have rights for identityCheck.");
                }
            } else {
                throw new MyAuthenticationException("You have to be log in for identity check.");
            }
        }

        newMember = this.memberService.create(newMember);

        return new ResponseEntity<>(convertToDto(newMember), HttpStatus.CREATED);
    }

    @PatchMapping("/members/{memberId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN')")
    public ResponseEntity<?> deletionRequest(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member deleteMember = this.memberService.getEntityById(memberId);
        deleteMember = this.memberService.deleteRequest(loginMember, deletedCreateDto.getDeletedComment(), deleteMember);

        return new ResponseEntity<>(convertToDto(deleteMember), HttpStatus.OK);
    }

    @PatchMapping("/members/{memberId}/passwords")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> changePassword(@Validated @RequestBody ChangePasswordPatchDto changePasswordPatchDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member updateMember = this.memberService.getEntityById(memberId);

        updateMember = this.memberService.changePassword(changePasswordPatchDto.getOldPassword(), changePasswordPatchDto.getNewPassword(), updateMember);

        return new ResponseEntity<>(convertToDto(updateMember), HttpStatus.OK);
    }

    @PutMapping("/members/{memberId}")
    public ResponseEntity<?> update(@Validated @RequestBody MemberPutDto updateMemberDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        if (updateMemberDto.getIdentityCheck() && !loginMember.hasRole(RoleTypeEnum.ROLE_GOD_ADMIN)) {
            throw new AccessDeniedException("You do not have rights to change attributes of identity check user.");
        }

        Member member = this.memberService.getEntityById(memberId);

        if (memberService.existsByActiveEmail(updateMemberDto.getActiveEmail()) && !member.getActiveEmail().equals(updateMemberDto.getActiveEmail())) {
            throw new AttributeOfEntityTakenException("Email is already taken!");
        }


        Member newMember = convertToEntityUpdate(member, updateMemberDto);


        if (updateMemberDto.getIdentityCheck()) {

            if (loginMember != null) {

                if (loginMember.hasRole(RoleTypeEnum.ROLE_REGISTRAR) || loginMember.hasRole(RoleTypeEnum.ROLE_NET_ADMIN)) {
                    newMember = convertToEntityUpdate(member, updateMemberDto, loginMember);
                } else {
                    throw new AccessDeniedException("You do not have rights for identityCheck.");
                }
            } else {
                throw new MyAuthenticationException("You have to be log in for identity check.");
            }
        }

        newMember = this.memberService.update(newMember);

        return new ResponseEntity<>(convertToDto(newMember), HttpStatus.CREATED);
    }


    private Member convertToEntity(MemberCreateDto memberCreateDto, Member identityCheckBy) {

        Member member = convertToEntity(memberCreateDto);
        member.setIdentityCheckBy(identityCheckBy);
        member.setIdentityCheck(true);
        member.setIdentityCheckAt(LocalDateTime.now());

        return member;
    }

    @Override
    public Member convertToEntity(MemberCreateDto memberCreateDto) {
        Country country = this.countryService.getByCountryShort(memberCreateDto.getCountryShort());

        Member member = modelMapper.map(memberCreateDto, Member.class);
        member.setPassword(passwordEncoder.encode(memberCreateDto.getPassword()));
        member.setCountry(country);
        return member;
    }

    private Member convertToEntityUpdate(Member member, MemberPutDto memberPutDto, Member identityCheckBy) {
        Member newMember = convertToEntityUpdate(member, memberPutDto);
        newMember.setIdentityCheckBy(identityCheckBy);
        newMember.setIdentityCheck(true);
        newMember.setIdentityCheckAt(LocalDateTime.now());
        return newMember;
    }

    private Member convertToEntityUpdate(Member member, MemberPutDto memberPutDto) {
        Country country = this.countryService.getByCountryShort(memberPutDto.getCountryShort());

        modelMapper.map(memberPutDto, member);

        member.setCountry(country);
        return member;
    }


    @Override
    protected Class<Member> getEntityClass() {
        return Member.class;
    }

    @Override
    protected Class<MemberResponseDto> getDtoClass() {
        return MemberResponseDto.class;
    }
}
