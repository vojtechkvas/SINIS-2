package cz.cvut.fit.kvasvojt.sinis.fitness.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.fitness.business.GymAccessLogService;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.fitness.dto.GymAccessLogCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.dto.GymAccessLogResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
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

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Fitness")
public class GymAccessLogController extends AbstractModelMapperController<GymAccessLog, GymAccessLogResponseDto, GymAccessLogCreateDto> {

    private final GymAccessLogService gymAccessLogService;

    GymAccessLogController(ModelMapper modelMapper, GymAccessLogService gymAccessLogService) {
        super(modelMapper);
        this.gymAccessLogService = gymAccessLogService;
    }


    @GetMapping(value = "/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    public ResponseEntity<Collection<GymAccessLogResponseDto>> getAll() {
        return ResponseEntity.ok(convertManyToDTO(gymAccessLogService.getAll()));
    }

    @Operation(summary = "Get", description = "Get myResource!")
    @GetMapping("/members/{idMember}/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdminOrOwner(authentication, #idMember)")
    public Collection<GymAccessLogResponseDto> getAllByMemberId(@PathVariable Long idMember) {
        return convertManyToDTO(gymAccessLogService.getByMemberId(idMember));
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/gym-access-logs")
    @PreAuthorize("@myAuthorization.isGymAdmin(authentication)")
    public GymAccessLogResponseDto create(@Validated @RequestBody GymAccessLogCreateDto gymAccessLogCreateDto, @AuthenticationPrincipal Member loginMember) {

        GymAccessLog newGymAccessLog = this.gymAccessLogService.create(loginMember, gymAccessLogCreateDto);

        return convertToDto(newGymAccessLog);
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
