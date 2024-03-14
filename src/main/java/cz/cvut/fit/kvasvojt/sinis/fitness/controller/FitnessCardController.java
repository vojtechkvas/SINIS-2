package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardResponseDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.FitnessCardCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
public class FitnessCardController extends AbstractDeleteAndMemberController<FitnessCard, FitnessCardResponseDto, FitnessCardCreateDto> {

    private final FitnessCardService fitnessCardService;
    private final MemberService memberService;

    FitnessCardController(ModelMapper modelMapper, FitnessCardService fitnessCardService, MemberService memberService) {
        super(modelMapper);
        this.fitnessCardService = fitnessCardService;
        this.memberService = memberService;
    }

    @GetMapping("/fitness-cards")
    Object getAllFormatted(@RequestParam(required = false, defaultValue = "true") boolean isCardForCardReader) {
        Iterable<FitnessCard> fitnessCardList = fitnessCardService.getAll(isCardForCardReader);
        if (isCardForCardReader) {
            return generateCardReaderResponse(fitnessCardList);
        }
        return convertManyToDTO(fitnessCardList);

    }

    @Override
    @GetMapping("/members/{memberId}/fitness-cards")
    public Iterable<FitnessCardResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/fitness-cards")
    public ResponseEntity<?> create(@Validated @RequestBody FitnessCardCreateDto fitnessCardCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        FitnessCard newFitnessCard = convertToEntity(loginMember, fitnessCardCreateDto, member);

        newFitnessCard = this.fitnessCardService.create(newFitnessCard);

        return new ResponseEntity<>(convertToDto(newFitnessCard), HttpStatus.CREATED);
    }

    protected FitnessCard convertToEntity(Member createdBy, FitnessCardCreateDto dto, Member member) {
        FitnessCard newFitnessCard = modelMapper.map(dto, getEntityClass());
        newFitnessCard.setCreatedBy(createdBy);
        newFitnessCard.setMember(member);
        return newFitnessCard;
    }


    @Override
    @PatchMapping("/fitness-cards/{fitnessCardsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long fitnessCardsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, fitnessCardsId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<FitnessCard> getService() {
        return fitnessCardService;
    }


    @Override
    protected Class<FitnessCard> getEntityClass() {
        return FitnessCard.class;
    }

    @Override
    protected Class<FitnessCardResponseDto> getDtoClass() {
        return FitnessCardResponseDto.class;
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
                                        .anyMatch(roleType -> roleType == RoleTypeEnum.ROLE_GYM_ADMIN)
                        )
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("items", dictionary);

        return response;
    }


}
