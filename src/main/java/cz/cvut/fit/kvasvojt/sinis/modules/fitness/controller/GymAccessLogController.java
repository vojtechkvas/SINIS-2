package cz.cvut.fit.kvasvojt.sinis.modules.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.business.FitnessCardService;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.business.GymAccessLogService;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto.GymAccessLogCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto.GymAccessLogResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@Tag(name = "Fitness")
public class GymAccessLogController extends AbstractModelMapperController<GymAccessLog, GymAccessLogResponseDto, GymAccessLogCreateDto> {

    private final GymAccessLogService gymAccessLogService;
    private final FitnessCardService fitnessCardService;

    GymAccessLogController(ModelMapper modelMapper, GymAccessLogService gymAccessLogService, FitnessCardService fitnessCardService) {
        super(modelMapper);
        this.gymAccessLogService = gymAccessLogService;
        this.fitnessCardService = fitnessCardService;
    }

    @Operation(summary = "Get all gym access logs", description = "This endpoint will return all gym access logs.")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping(value = "/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    public ResponseEntity<Collection<GymAccessLogResponseDto>> getAll() {
        return ResponseEntity.ok(convertManyToDTO(gymAccessLogService.getAll()));
    }

    @Operation(summary = "Get all gym access logs related to member", description = "This endpoint will return all gym access logs related to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @GetMapping("/members/{idMember}/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #idMember)")
    public Collection<GymAccessLogResponseDto> getAllByMemberId(@PathVariable Long idMember) {
        return convertManyToDTO(gymAccessLogService.getByMemberId(idMember));
    }

    @Operation(summary = "Create gym access log", description = "Create gym access log and link it to fitness card.")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    public GymAccessLogResponseDto create(@Validated @RequestBody GymAccessLogCreateDto gymAccessLogCreateDto, @AuthenticationPrincipal Member loginMember) {

        GymAccessLog newGymAccessLog = this.convertToEntity(gymAccessLogCreateDto, loginMember);


        newGymAccessLog = this.gymAccessLogService.create(newGymAccessLog);

        return convertToDto(newGymAccessLog);
    }

    protected GymAccessLog convertToEntity(GymAccessLogCreateDto gymAccessLogCreateDto, Member createdBy) {

        FitnessCard fitnessCard = this.fitnessCardService.getByCardPrint(gymAccessLogCreateDto.getCardPrint());

        GymAccessLog gymAccessLog = convertToEntity(gymAccessLogCreateDto);
        gymAccessLog.setCreatedBy(createdBy);
        gymAccessLog.setFitnessCard(fitnessCard);

        return gymAccessLog;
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
