package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.fitness.business.exception.FitnessCardIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardGetDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardPostDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class FitnessCardController extends AbstractDeleteController<FitnessCard, FitnessCardGetDto, FitnessCardPostDto> {

    private final FitnessCardService fitnessCardService;
    private final MemberService memberService;

    FitnessCardController(ModelMapper modelMapper, FitnessCardService fitnessCardService, MemberService memberService) {
        super(modelMapper);
        this.fitnessCardService = fitnessCardService;
        this.memberService = memberService;
    }

    @GetMapping("/fitness-cards")
    List<FitnessCardGetDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isCardValid) {
        return convertManyToDTO(fitnessCardService.readAll(isCardValid));
    }

    @GetMapping("/members/{memberId}/fitness-cards")
    List<FitnessCardGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(fitnessCardService.readByMemberId(memberId, isDeletionRequested));
    }


    @PostMapping("/members/{memberId}/fitness-cards")
    public ResponseEntity<?> create(@Validated @RequestBody FitnessCardPostDto fitnessCardPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }


        FitnessCard newFitnessCard = convertToEntity(loginMember, fitnessCardPostDto, memberOptional.get());

        try {
            newFitnessCard = this.fitnessCardService.create(newFitnessCard);
        } catch (FitnessCardIsAlreadyTaken e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }


        return new ResponseEntity<>(convertToDto(newFitnessCard), HttpStatus.CREATED);
    }

    protected FitnessCard convertToEntity(Member createdBy, FitnessCardPostDto dto, Member member) {
        FitnessCard newFitnessCard = modelMapper.map(dto, getEntityClass());
        newFitnessCard.setCreatedBy(createdBy);
        newFitnessCard.setMember(member);
        return newFitnessCard;
    }


    @Override
    @PatchMapping("/fitness-cards/{fitnessCardsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long fitnessCardsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, fitnessCardsId, loginMember);
    }

    @Override
    protected AbstractDeleteService<FitnessCard> getService() {
        return fitnessCardService;
    }


    @Override
    protected Class<FitnessCard> getEntityClass() {
        return FitnessCard.class;
    }

    @Override
    protected Class<FitnessCardGetDto> getDtoClass() {
        return FitnessCardGetDto.class;
    }
}
