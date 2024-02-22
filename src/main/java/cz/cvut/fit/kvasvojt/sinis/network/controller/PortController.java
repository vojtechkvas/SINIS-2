package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.PortGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.PortPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PortController extends AbstractDeleteController<Port, PortGetDto, PortPostDto> {

    private final PortService portService;
    private final SocketService socketService;
    private final SwitchService switchService;

    PortController(ModelMapper modelMapper, PortService portService, SocketService socketService, SwitchService switchService) {
        super(modelMapper);
        this.portService = portService;
        this.socketService = socketService;
        this.switchService = switchService;
    }

    @GetMapping("/ports")
    List<PortGetDto> getAll(@RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(portService.getAllByDeletion(isDeletionRequested));
    }

    @PostMapping("/switches/{switchId}/ports")
    public ResponseEntity<?> create(@Validated @RequestBody PortPostDto portPostDto, @PathVariable Long switchId, @AuthenticationPrincipal Member loginMember) {
        Port newPort = convertToEntity(loginMember, portPostDto, switchId);

        newPort = this.portService.create(newPort );

        return new ResponseEntity<>(convertToDto(newPort), HttpStatus.CREATED);
    }


    protected Port convertToEntity(Member createdBy, PortPostDto portPostDto, Long switchId) {

        Port newPort = modelMapper.map(portPostDto, getEntityClass());
        newPort.setCreatedBy(createdBy);

        if (portPostDto.getSocketId() != null) {
            newPort.setSocket(socketService.getEntityById(portPostDto.getSocketId()));
        }
        newPort.setSwitchEntity(switchService.getEntityById(switchId));

        return newPort;
    }


    @Override
    @PatchMapping("/ports/{portId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long portId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, portId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Port> getService() {
        return portService;
    }

    @Override
    protected Class<Port> getEntityClass() {
        return Port.class;
    }

    @Override
    protected Class<PortGetDto> getDtoClass() {
        return PortGetDto.class;
    }
}
