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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
@RequestMapping("/")
public class MemberController {

    private final MemberService memberService;
    private final ModelMapper modelMapper;

    MemberController(MemberService memberService, ModelMapper modelMapper) {
        this.memberService = memberService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/members")
    List<MemberGetDto> getAll() {
        return convertManyToDTO(memberService.getAll());
    }

    @PostMapping("/members")
    public ResponseEntity<?> create(@Validated @RequestBody Member newNationality) throws Address.EntityStateException {

        try {
            this.memberService.create(newNationality);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exist.");

        }

        return new ResponseEntity<>(convertToDto(newNationality), HttpStatus.CREATED);
    }


    private Member convertToEntity(MemberPostDto nationalityDto) {
        return modelMapper.map(nationalityDto, Member.class);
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
