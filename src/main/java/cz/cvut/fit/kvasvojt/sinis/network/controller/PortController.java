package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.network.dto.PortCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.PortResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class PortController extends AbstractDeleteController<Port, PortResponseDto, PortCreateDto> {

    private final PortService portService;
    private final SocketService socketService;
    private final SwitchService switchService;

    public PortController(ModelMapper modelMapper, PortService portService, SocketService socketService, SwitchService switchService) {
        super(modelMapper);
        this.portService = portService;
        this.socketService = socketService;
        this.switchService = switchService;
    }

    @GetMapping("/ports")
    @PreAuthorize("@networkAuthorization.isNetAdmin(authentication)")
    public Iterable<PortResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(portService.getAll(isNotDeleted));
    }

    @PostMapping("/ports")
    @PreAuthorize("@networkAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<?> create(@Validated @RequestBody PortCreateDto portCreateDto, @AuthenticationPrincipal Member loginMember) {

        Port newPort = convertToEntity(portCreateDto, loginMember);

        newPort = this.portService.create(newPort);

        return new ResponseEntity<>(convertToDto(newPort), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/ports/{portId}")
    @PreAuthorize("@networkAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long portId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, portId, loginMember);
    }

    @Override
    protected Port convertToEntity(PortCreateDto portCreateDto, Member createdBy) {

        Port newPort = super.convertToEntity(portCreateDto, createdBy);

        /*
        if (portCreateDto.getSocketId() != null) {
            newPort.setSocket(socketService.getEntityById(portCreateDto.getSocketId()));
        }

        if (portCreateDto.getIdSwitch() != null) {
            newPort.setSwitchEntity(switchService.getEntityById(portCreateDto.getIdSwitch()));
        }
        */
        newPort.setSocket(socketService.getNotDeletedEntityById(portCreateDto.getIdSocket()));
        newPort.setSwitchEntity(switchService.getNotDeletedEntityById(portCreateDto.getIdSwitch()));


        return newPort;
    }




    @Override
    protected AbstractDeletedService<Port> getService() {
        return portService;
    }

    @Override
    protected Class<Port> getEntityClass() {
        return Port.class;
    }

    @Override
    protected Class<PortResponseDto> getDtoClass() {
        return PortResponseDto.class;
    }
}
