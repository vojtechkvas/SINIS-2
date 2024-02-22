package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SwitchGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SwitchPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SwitchController extends AbstractDeleteController<Switch, SwitchGetDto, SwitchPostDto> {

    private final SwitchService switchService;
    private final MemberService memberService;

    SwitchController(ModelMapper modelMapper, SwitchService switchService, MemberService memberService) {
        super(modelMapper);
        this.switchService = switchService;
        this.memberService = memberService;
    }

    @GetMapping("/switches")
    List<SwitchGetDto> getAllByMemberId(@RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(switchService.getAllByDeletion(isDeletionRequested));
    }


    @PostMapping("/switches")
    public ResponseEntity<?> create(@Validated @RequestBody SwitchPostDto switchPostDto, @AuthenticationPrincipal Member loginMember) {

        Switch newSwitch = convertToEntity(switchPostDto, loginMember);
        newSwitch = this.switchService.create(newSwitch);

        return new ResponseEntity<>(convertToDto(newSwitch), HttpStatus.CREATED);
    }

    private Switch convertToEntity(SwitchPostDto switchPostDto, Member loginMember) {
        Switch newSwitch = convertToEntity(switchPostDto);
        newSwitch.setCreatedBy(loginMember);

        return newSwitch;
    }

    @Override
    @PatchMapping("/switches/{switchId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long switchId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, switchId, loginMember);
    }

    @Override
    protected Class<Switch> getEntityClass() {
        return Switch.class;
    }

    @Override
    protected Class<SwitchGetDto> getDtoClass() {
        return SwitchGetDto.class;
    }

    @Override
    protected AbstractDeleteService<Switch> getService() {
        return switchService;
    }
}
