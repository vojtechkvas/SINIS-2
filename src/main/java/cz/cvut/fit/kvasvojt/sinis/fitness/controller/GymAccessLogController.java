package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.fitness.business.GymAccessLogService;
import cz.cvut.fit.kvasvojt.sinis.fitness.business.exception.FitnessCardIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardGetDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardPostDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.GymAccessLogGetDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.GymAccessLogPostDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.AbstractController;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
public class GymAccessLogController extends MyModelMapper<GymAccessLog, GymAccessLogGetDto, GymAccessLogPostDto> {

    private final GymAccessLogService gymAccessLogService;
    private final MemberService memberService;

    GymAccessLogController(ModelMapper modelMapper, GymAccessLogService gymAccessLogService, MemberService memberService) {
        super(modelMapper);
        this.gymAccessLogService = gymAccessLogService;
        this.memberService = memberService;
    }

    @GetMapping("/gym-access-logs")
    List<GymAccessLogGetDto> getAllByMemberId() {
        return convertManyToDTO(gymAccessLogService.getAll());
    }

    @GetMapping("/members/{memberId}/gym-access-logs")
    List<GymAccessLogGetDto> getAllByMemberId(@PathVariable Long memberId) {
        return convertManyToDTO(gymAccessLogService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/gym-access-logs")
    public ResponseEntity<?> create(@Validated @RequestBody GymAccessLogPostDto gymAccessLogPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }


        GymAccessLog newGymAccessLog ;

        try {
            newGymAccessLog = this.gymAccessLogService.create(loginMember, gymAccessLogPostDto, memberOptional.get());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (FitnessCardIsAlreadyTaken e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

        return new ResponseEntity<>(convertToDto(newGymAccessLog), HttpStatus.CREATED);
    }

    @PostMapping("/gym-access-logs")
    public ResponseEntity<?> create(@Validated @RequestBody GymAccessLogPostDto gymAccessLogPostDto, @AuthenticationPrincipal Member loginMember) {


        GymAccessLog newGymAccessLog ;

        try {
            newGymAccessLog = this.gymAccessLogService.create(loginMember, gymAccessLogPostDto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (FitnessCardIsAlreadyTaken e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

        return new ResponseEntity<>(convertToDto(newGymAccessLog), HttpStatus.CREATED);
    }


    @Override
    protected Class<GymAccessLog> getEntityClass() {
        return GymAccessLog.class;
    }

    @Override
    protected Class<GymAccessLogGetDto> getDtoClass() {
        return GymAccessLogGetDto.class;
    }

/*
    @Override
    @PatchMapping("/gym-access-logs/{fitnessCardsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long fitnessCardsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, fitnessCardsId, loginMember);
    }
    */
}
