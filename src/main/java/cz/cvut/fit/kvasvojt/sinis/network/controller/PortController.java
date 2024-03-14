package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.PortResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.PortCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public Iterable<PortResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(portService.getAll(isNotDeleted));
    }

    @PostMapping("/switches/{switchId}/ports")
    public ResponseEntity<?> create(@Validated @RequestBody PortCreateDto portCreateDto, @PathVariable Long switchId, @AuthenticationPrincipal Member loginMember) {
        Port newPort = convertToEntity(loginMember, portCreateDto, switchId);

        newPort = this.portService.create(newPort);

        return new ResponseEntity<>(convertToDto(newPort), HttpStatus.CREATED);
    }


    protected Port convertToEntity(Member createdBy, PortCreateDto portCreateDto, Long switchId) {

        Port newPort = modelMapper.map(portCreateDto, getEntityClass());
        newPort.setCreatedBy(createdBy);

        if (portCreateDto.getSocketId() != null) {
            newPort.setSocket(socketService.getEntityById(portCreateDto.getSocketId()));
        }
        newPort.setSwitchEntity(switchService.getEntityById(switchId));

        return newPort;
    }


    @Override
    @PatchMapping("/ports/{portId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long portId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, portId, loginMember);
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
