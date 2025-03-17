package cz.cvut.fit.kvasvojt.sinis.modules.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto.FitnessCardCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto.FitnessCardResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.RoleTypeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
@Tag(name = "Fitness")
public class FitnessCardController extends AbstractMemberController<FitnessCard, FitnessCardResponseDto, FitnessCardCreateDto> {

    private final FitnessCardService fitnessCardService;
    private final RoleAssignmentService roleAssignmentService;

    FitnessCardController(ModelMapper modelMapper, FitnessCardService fitnessCardService, MemberService memberService, RoleAssignmentService roleAssignmentService) {
        super(modelMapper, memberService);
        this.fitnessCardService = fitnessCardService;
        this.roleAssignmentService = roleAssignmentService;
    }


    @Operation(summary = "Get all fitness cards for card reader or for admin", description = "This endpoint return fitness card in two format first is for gym admin and second is for administrator. Parameter isValid can filter out every invalid card and display all valid cards.")
    @ApiResponse(responseCode = "200", content = @Content(array = @ArraySchema(schema = @Schema(implementation = FitnessCardResponseDto.class))))
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/fitness-cards")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    Object getAllFormatted(
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.ASC)
            Pageable pageable,
            @Parameter(description = "Flag to indicate if invalid cards should be filtered out", example = "false")
            @RequestParam(required = false, defaultValue = "true", name = "isValid") boolean isValid,
            @Parameter(description = "Flag to indicate if data is for card reader", example = "false")
            @RequestParam(required = false, defaultValue = "true", name = "isForCardReader") boolean isForCardReader) {

        Iterable<FitnessCard> fitnessCardList = fitnessCardService.getAll(pageable, isValid);
        if (isForCardReader) {
            return generateCardReaderResponse(fitnessCardList);
        }

        return convertManyToDTO(fitnessCardList);
    }

    @Operation(summary = "Get all fitness cards related to member", description = "This endpoint return fitness card related to member. Endpoint can filter out deleted cards.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/fitness-cards")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #idMember)")
    public ResponseEntity<Page<FitnessCardResponseDto>> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            Map<String, String> filterParams,
            @RequestParam(required = false, defaultValue = "sort=createdAt,DESC")
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAllByMemberId(idMember, isNotDeleted, filterParams, pageable);
    }

    @Operation(summary = "Create fitness card", description = "Create fitness card and add it to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\": \"Member already owns valid fitness card.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/fitness-cards")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #fitnessCardCreateDto.getIdMember())")
    public ResponseEntity<FitnessCardResponseDto> create(@Validated @RequestBody FitnessCardCreateDto fitnessCardCreateDto, @AuthenticationPrincipal Member loginMember) {

        FitnessCard newFitnessCard = convertToEntity(fitnessCardCreateDto, loginMember);
        newFitnessCard = this.fitnessCardService.create(newFitnessCard);

        return new ResponseEntity<>(convertToDto(newFitnessCard), HttpStatus.CREATED);
    }

    @Operation(summary = "Delete fitness card", description = "This endpoint will soft delete fitness card. In another words it will fill attributes related to deletion.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/fitness-cards/{idFitnessCard}")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, @fitnessCardService.getEntityById(#idFitnessCard).getMember().getIdMember())")
    public ResponseEntity<FitnessCardResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                           @Parameter(description = "The id of the FitnessCard to delete", example = "{{idFitnessCard}}", required = true) @PathVariable Long idFitnessCard,
                                                           @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idFitnessCard, loginMember);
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
                                "mail", i.getMember().getActiveEmail(),
                                "admin_gym", roleAssignmentService.getValidRolesForMemberByActiveEmail(
                                                i.getMember().getActiveEmail(),
                                                BlockAccessTypeEnum.NETWORK_ACCESS,
                                                BlockAccessTypeEnum.GYM_ACCESS
                                        ).stream()
                                        .map(Role::getType)
                                        .anyMatch(roleType -> roleType == RoleTypeEnum.ROLE_GYM_ADMIN)
                        )
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("items", dictionary);

        return response;
    }


}
