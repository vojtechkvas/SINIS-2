package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
@Validated
@RequestMapping("/")
public class MemberController {

    private final MemberService memberService;
    private final ModelMapper modelMapper;
    private PasswordEncoder passwordEncoder;

    MemberController(MemberService memberService, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.memberService = memberService;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/members")
    List<MemberGetDto> getAll() {
        return convertManyToDTO(memberService.getAll());
    }

    @PostMapping("/members")
    public ResponseEntity<?> create(@Validated @RequestBody MemberPostDto newMemberDto) throws Address.EntityStateException {
   /*     if (memberService.existsByActiveMail(newMember.getActiveMail())) {
            return new ResponseEntity<>("Username is taken!", HttpStatus.BAD_REQUEST);
        }
*/
        Member newMember;
        try {
            newMember = this.memberService.create(convertToEntity(newMemberDto));
        } catch (IllegalArgumentException e) {
            System.out.println(e);
            System.out.println(e);
            System.out.println(e);
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exist.");

        }

        return new ResponseEntity<>(convertToDto(newMember), HttpStatus.CREATED);
    }


    private Member convertToEntity(MemberPostDto memberPostDto) {
        Member member = modelMapper.map(memberPostDto, Member.class);
        // Optionally handle password encoding here if needed
        member.setPassword(passwordEncoder.encode(memberPostDto.getPassword()));
        return member;
    }

    private MemberGetDto convertToDto(Member nationality) {
        return modelMapper.map(nationality, MemberGetDto.class);
    }

    private List<MemberGetDto> convertManyToDTO(Iterable<Member> nationality) {
        return StreamSupport.stream(nationality.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
