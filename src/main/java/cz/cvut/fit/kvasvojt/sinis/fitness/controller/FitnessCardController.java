package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardGetDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardPostDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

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
    Object getAll(@RequestParam(required = false, defaultValue = "true") boolean isCardForCardReader) {
        Iterable<FitnessCard> fitnessCardList = fitnessCardService.readAll(isCardForCardReader);
        if (isCardForCardReader) {
            return generateCardReaderResponse(fitnessCardList);
        }
        return convertManyToDTO(fitnessCardList);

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

        newFitnessCard = this.fitnessCardService.create(newFitnessCard);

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

    public Map<String, Object> generateCardReaderResponse(Iterable<FitnessCard> cards) {
        Map<String, Object> dictionary = StreamSupport.stream(cards.spliterator(), true)
                .collect(Collectors.toMap(
                        FitnessCard::getCardPrint,
                        i -> Map.of(
                                "master_flag", true,
                                "id_member", i.getMember().getId(),
                                "first_name", i.getMember().getFirstName(),
                                "last_name", i.getMember().getLastName(),
                                //         "id_ref_member", i.getId_ref_member(),
                                "mail", i.getMember().getActiveEmail(),
                                "admin_gym", i.getMember().getRoles().stream()
                                        .map(Role::getType)
                                        .anyMatch(roleType -> roleType == RoleTypeEnum.GYM_ADMIN)
                        )
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("items", dictionary);

        return response;
    }


}
