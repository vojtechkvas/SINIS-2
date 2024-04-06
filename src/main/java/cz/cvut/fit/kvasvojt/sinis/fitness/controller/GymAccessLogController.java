package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.fitness.business.GymAccessLogService;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.fitness.dto.GymAccessLogCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.dto.GymAccessLogResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class GymAccessLogController extends AbstractModelMapperController<GymAccessLog, GymAccessLogResponseDto, GymAccessLogCreateDto> {

    private final GymAccessLogService gymAccessLogService;
    private final MemberService memberService;

    GymAccessLogController(ModelMapper modelMapper, GymAccessLogService gymAccessLogService, MemberService memberService) {
        super(modelMapper);
        this.gymAccessLogService = gymAccessLogService;
        this.memberService = memberService;
    }

    @GetMapping("/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    Iterable<GymAccessLogResponseDto> getAll() {
        return convertManyToDTO(gymAccessLogService.getAll());
    }

    @GetMapping("/members/{idMember}/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #idMember)")
    Iterable<GymAccessLogResponseDto> getAllByMemberId(@PathVariable Long idMember) {
        return convertManyToDTO(gymAccessLogService.getByMemberId(idMember));
    }

    @PostMapping("/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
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
}
