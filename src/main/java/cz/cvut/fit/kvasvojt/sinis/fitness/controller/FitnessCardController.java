package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.dto.FitnessCardCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.dto.FitnessCardResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Fitness", description = "Groups all endpoints that are related to fitness.")
public class FitnessCardController extends AbstractMemberController<FitnessCard, FitnessCardResponseDto, FitnessCardCreateDto> {

    private final FitnessCardService fitnessCardService;

    FitnessCardController(ModelMapper modelMapper, FitnessCardService fitnessCardService, MemberService memberService) {
        super(modelMapper, memberService);
        this.fitnessCardService = fitnessCardService;
    }


    @Operation(summary = "Get Hello Message", description = "Returns a simple hello message.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", content = @Content(schema = @Schema(implementation = FitnessCardResponseDto.class))),
    })
    @GetMapping("/fitness-cards")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    Object getAllFormatted(
            @RequestParam(required = false, defaultValue = "true") boolean isValid,
            @RequestParam(required = false, defaultValue = "true") boolean isForCardReader) {
        Iterable<FitnessCard> fitnessCardList = fitnessCardService.getAll(isValid);
        System.out.println(isForCardReader);
        if (isForCardReader) {
            return generateCardReaderResponse(fitnessCardList);
        }
        return convertManyToDTO(fitnessCardList);
    }


    @Override
    @GetMapping("/members/{idMember}/fitness-cards")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #idMember)")
    public Collection<FitnessCardResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/fitness-cards")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #fitnessCardCreateDto.getIdMember())")
    public ResponseEntity<FitnessCardResponseDto> create(@Validated @RequestBody FitnessCardCreateDto fitnessCardCreateDto, @AuthenticationPrincipal Member loginMember) {

        FitnessCard newFitnessCard = convertToEntity(fitnessCardCreateDto, loginMember);
        newFitnessCard = this.fitnessCardService.create(newFitnessCard);

        return new ResponseEntity<>(convertToDto(newFitnessCard), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/fitness-cards/{idFitnessCards}")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, @fitnessCardService.getEntityById(#idFitnessCards).getMember().getIdMember())")
    public ResponseEntity<FitnessCardResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idFitnessCards, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idFitnessCards, loginMember);
    }

    @Override
    protected AbstractMemberService<FitnessCard> getService() {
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
