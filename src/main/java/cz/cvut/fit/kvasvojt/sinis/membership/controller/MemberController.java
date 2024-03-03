package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.ChangePasswordPatchDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberPutDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyAuthenticationException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.AuthenticationException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@Validated
public class MemberController extends MyModelMapper<Member, MemberGetDto, MemberPostDto> {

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
    List<MemberGetDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isIdentityCheck,
                              @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested
    ) {
        return convertManyToDTO(memberService.getAllMembersIdentityCheckAndDeletionCheck(isIdentityCheck, isDeletionRequested));
    }

    @GetMapping("/members/{memberId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    ResponseEntity<MemberGetDto> getById(@PathVariable Long memberId) {
        Member member = this.memberService.getEntityById(memberId);

        return new ResponseEntity<>(convertToDto(member), HttpStatus.OK);
    }

    @PostMapping("/members")
    public ResponseEntity<?> create(@Validated @RequestBody MemberPostDto newMemberDto, @AuthenticationPrincipal Member loginMember) {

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
    public ResponseEntity<?> deletionRequest(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member updateMember = this.memberService.getEntityById(memberId);

        updateMember = this.memberService.deleteRequest(loginMember, deletedPostDto.getDeletedComment(), updateMember);

        return new ResponseEntity<>(convertToDto(updateMember), HttpStatus.OK);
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

        System.out.println(  "member"  );
        System.out.println(  member  );
        System.out.println(  member.getPassword()  );
        System.out.println(  member.getIdMember()  );
        System.out.println(  memberId  );
        Member newMember = convertToEntityUpdate(member, updateMemberDto);
        System.out.println(  member.getPassword()  );;
        System.out.println(  member.getPassword()  );;
        System.out.println(  member.getPassword()  );;
        System.out.println(  member.getPassword()  );;
        System.out.println(  member.getPassword()  );;
        System.out.println(  member.getPassword()  );

        if (updateMemberDto.getIdentityCheck()) {

            if (loginMember != null) {

                if (loginMember.hasRole(RoleTypeEnum.ROLE_REGISTRAR) || loginMember.hasRole(RoleTypeEnum.ROLE_NET_ADMIN)) {

                    System.out.println( " member.getPassword() " );
                    System.out.println(  member.getPassword()  );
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


    private Member convertToEntity(MemberPostDto memberPostDto, Member identityCheckBy) {

        Member member = convertToEntity(memberPostDto);
        member.setIdentityCheckBy(identityCheckBy);
        member.setIdentityCheck(true);
        member.setIdentityCheckAt(LocalDateTime.now());

        return member;
    }

    @Override
    public Member convertToEntity(MemberPostDto memberPostDto) {
        Country country = this.countryService.getByCountryShort(memberPostDto.getCountryShort());

        Member member = modelMapper.map(memberPostDto, Member.class);
        member.setPassword(passwordEncoder.encode(memberPostDto.getPassword()));
        member.setCountry(country);
        return member;
    }

    private Member convertToEntityUpdate(Member member, MemberPutDto memberPutDto, Member identityCheckBy) {
        System.out.println(   "convertToEntityUp date "    );
        System.out.println(   identityCheckBy.getPassword()    );
        System.out.println(   member.getPassword()    );
        Member newMember = convertToEntityUpdate(member, memberPutDto);
        newMember.setIdentityCheckBy(identityCheckBy);
        newMember.setIdentityCheck(true);
        newMember.setIdentityCheckAt(LocalDateTime.now());
        return newMember;
    }

    private Member convertToEntityUpdate(Member member, MemberPutDto memberPutDto) {
        System.out.println(   "convertToEntityUpdate 2"    );
        Country country = this.countryService.getByCountryShort(memberPutDto.getCountryShort());

        System.out.println(   member.getPassword()   );
        modelMapper.map(memberPutDto, member);
        System.out.println(   member.getPassword()   );
        System.out.println( "  member.getPassword() "  );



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
}
