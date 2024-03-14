package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SwitchResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SwitchCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class SwitchController extends AbstractDeleteController<Switch, SwitchResponseDto, SwitchCreateDto> {

    private final SwitchService switchService;

    SwitchController(ModelMapper modelMapper, SwitchService switchService) {
        super(modelMapper);
        this.switchService = switchService;
    }

    @Override
    @GetMapping("/switches")
    public Iterable<SwitchResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }


    @PostMapping("/switches")
    public ResponseEntity<?> create(@Validated @RequestBody SwitchCreateDto switchCreateDto, @AuthenticationPrincipal Member loginMember) {

        Switch newSwitch = convertToEntity(switchCreateDto, loginMember);
        newSwitch = this.switchService.create(newSwitch);

        return new ResponseEntity<>(convertToDto(newSwitch), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/switches/{switchId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long switchId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, switchId, loginMember);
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
    protected AbstractDeletedService<Switch> getService() {
        return switchService;
    }
}
