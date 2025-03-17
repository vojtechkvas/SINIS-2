package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Switch;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.SwitchCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.SwitchResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

import java.util.Map;

@Tag(name = "Network")
@RestController
public class SwitchController extends AbstractDeleteController<Switch, SwitchResponseDto, SwitchCreateDto> {

    private final SwitchService switchService;

    SwitchController(ModelMapper modelMapper, SwitchService switchService) {
        super(modelMapper);
        this.switchService = switchService;
    }

    @Operation(
            summary = "Get all switches",
            description = "This endpoint return all switches."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/switches")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<Page<SwitchResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create switch",
            description = "Create switch"
    )
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Switch already exist with name: gretchen.name\"}")))
    @PostMapping("/switches")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<SwitchResponseDto> create(@Validated @RequestBody SwitchCreateDto switchCreateDto, @AuthenticationPrincipal Member loginMember) {

        Switch newSwitch = convertToEntity(switchCreateDto, loginMember);
        newSwitch = this.switchService.create(newSwitch);

        return new ResponseEntity<>(convertToDto(newSwitch), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete switch",
            description = "This endpoint will soft delete switch. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/switches/{idSwitch}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<SwitchResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                      @Parameter(description = "The id of the switch to delete", example = "{{idSwitch}}", required = true) @PathVariable Long idSwitch,
                                                      @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idSwitch, loginMember);
    }

    @Override
    protected Class<Switch> getEntityClass() {
        return Switch.class;
    }

    @Override
    protected Class<SwitchResponseDto> getDtoClass() {
        return SwitchResponseDto.class;
    }

    @Override
    protected AbstractDeleteService<Switch> getService() {
        return switchService;
    }
}
