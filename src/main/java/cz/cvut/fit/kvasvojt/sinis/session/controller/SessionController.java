package cz.cvut.fit.kvasvojt.sinis.session.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.session.business.SessionService;
import cz.cvut.fit.kvasvojt.sinis.session.controller.dto.SessionGetDto;
import cz.cvut.fit.kvasvojt.sinis.session.controller.dto.SessionPostDto;
import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.List;

@RestController
public class SessionController extends MyModelMapper<Session, SessionGetDto, SessionPostDto> {


    private final SessionService sessionService;

    SessionController(ModelMapper modelMapper, SessionService sessionService) {
        super(modelMapper);
        this.sessionService = sessionService;
    }


    @GetMapping("/sessions")
    List<SessionGetDto> getAll(

            @RequestParam(required = false) Long memberId,
            @RequestParam(required = false) Long deviceId,
            @RequestParam(defaultValue = "2000-01-01T00:00:00") LocalDateTime sessionStart,
            @RequestParam(defaultValue = "3000-01-01T00:00:00")  LocalDateTime sessionStop,
            @RequestParam(required = false) String macAddress,
            @RequestParam(defaultValue = "-1") int radius,
            @RequestParam(required = false) InetAddress ipv4Address,
            @RequestParam(required = false) InetAddress ipv6Address

    ) {

        System.out.println(memberId);
        System.out.println(deviceId);
        System.out.println(sessionStart);
        System.out.println(sessionStop);
        System.out.println(macAddress);
        System.out.println(radius);
        System.out.println(ipv4Address);
        System.out.println(ipv6Address);

        Iterable<Session> sessionList = sessionService.findFiltered(
                memberId,
                deviceId,
                sessionStart,
                sessionStop,
                macAddress,
                radius,
                ipv4Address,
                ipv6Address
        );

        return convertManyToDTO(sessionList);
    }


    @PostMapping("/sessions")
    public ResponseEntity<SessionGetDto> create(@Validated @RequestBody SessionPostDto sessionPostDto, @AuthenticationPrincipal Member loginMember) {

        System.out.println("newSession");
        System.out.println("newSession");
        Session newSession = convertToEntity(sessionPostDto, loginMember);

        System.out.println("newSession");
        System.out.println("newSession");
        System.out.println(newSession);
        newSession = this.sessionService.create(newSession);
        System.out.println(newSession);
        System.out.println(newSession);
        System.out.println(newSession);
        return new ResponseEntity<SessionGetDto>(convertToDto(newSession), HttpStatus.CREATED);
    }


    @Override
    protected Class<Session> getEntityClass() {
        return Session.class;
    }

    @Override
    protected Class<SessionGetDto> getDtoClass() {
        return SessionGetDto.class;
    }


    protected Session convertToEntity(SessionPostDto sessionPostDto, Member loginMember) {
        Session newSession = convertToEntity(sessionPostDto);
        newSession.setCreatedBy(loginMember);
        newSession.setDevice(sessionService.deviceMapping(newSession));
        newSession.setPort(sessionService.portMapping(newSession));
        return newSession;
    }

}
