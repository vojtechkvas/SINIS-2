package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.fitness.business.GymAccessLogService;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.GymAccessLogResponseDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.GymAccessLogCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class GymAccessLogController extends MyModelMapper<GymAccessLog, GymAccessLogResponseDto, GymAccessLogCreateDto> {

    private final GymAccessLogService gymAccessLogService;
    private final MemberService memberService;

    GymAccessLogController(ModelMapper modelMapper, GymAccessLogService gymAccessLogService, MemberService memberService) {
        super(modelMapper);
        this.gymAccessLogService = gymAccessLogService;
        this.memberService = memberService;
    }

    @GetMapping("/gym-access-logs")
    Iterable<GymAccessLogResponseDto> getAll() {
        return convertManyToDTO(gymAccessLogService.getAll());
    }

    @GetMapping("/members/{memberId}/gym-access-logs")
    Iterable<GymAccessLogResponseDto> getAllByMemberId(@PathVariable Long memberId) {
        return convertManyToDTO(gymAccessLogService.getByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/gym-access-logs")
    public ResponseEntity<?> create(@Validated @RequestBody GymAccessLogCreateDto gymAccessLogCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Member member = this.memberService.getEntityById(memberId);

        GymAccessLog newGymAccessLog = this.gymAccessLogService.create(loginMember, gymAccessLogCreateDto, member);

        return new ResponseEntity<>(convertToDto(newGymAccessLog), HttpStatus.CREATED);
    }

    @PostMapping("/gym-access-logs")
    public ResponseEntity<?> create(@Validated @RequestBody GymAccessLogCreateDto gymAccessLogCreateDto, @AuthenticationPrincipal Member loginMember) {

        GymAccessLog newGymAccessLog = this.gymAccessLogService.create(loginMember, gymAccessLogCreateDto);

        return new ResponseEntity<>(convertToDto(newGymAccessLog), HttpStatus.CREATED);
    }


    @Override
    protected Class<GymAccessLog> getEntityClass() {
        return GymAccessLog.class;
    }

    @Override
    protected Class<GymAccessLogResponseDto> getDtoClass() {
        return GymAccessLogResponseDto.class;
    }

/*
    @Override
    @PatchMapping("/gym-access-logs/{fitnessCardsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long fitnessCardsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, fitnessCardsId, loginMember);
    }
    */
}
