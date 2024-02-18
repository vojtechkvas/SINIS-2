package cz.cvut.fit.kvasvojt.sinis.session.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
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

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class SessionController extends MyModelMapper<Session, SessionGetDto, SessionPostDto> {


    private final SessionService sessionService;
    private final DeviceService deviceService;
    private final MemberService memberService;
    private final CountryService countryService;

    SessionController(ModelMapper modelMapper, SessionService sessionService, DeviceService deviceService, MemberService memberService, CountryService countryService) {
        super(modelMapper);
        this.sessionService = sessionService;
        this.deviceService = deviceService;
        this.memberService = memberService;
        this.countryService = countryService;
    }


    @GetMapping("/sessions")
    List<SessionGetDto> getAll() {
        return convertManyToDTO(sessionService.getAll());
    }


    @PostMapping("/sessions")
    public ResponseEntity<?> create(@Validated @RequestBody SessionPostDto sessionPostDto, @AuthenticationPrincipal Member loginMember) {

        Session newSession = convertToEntity(sessionPostDto, loginMember);

        newSession = this.sessionService.create(newSession);

        return new ResponseEntity<>(convertToDto(newSession), HttpStatus.CREATED);
    }



    @Override
    protected Class<Session> getEntityClass() {
        return Session.class;
    }

    @Override
    protected Class<SessionGetDto> getDtoClass() {
        return SessionGetDto.class;
    }

    protected Session convertToEntity(SessionPostDto sessionPostDto, Member createdBy) {
        Session newSession = convertToEntity(sessionPostDto);
        newSession.setCreatedBy(createdBy);
        System.out.println(  sessionPostDto.getMacAddress()     );
        System.out.println(  sessionPostDto.getMacAddress()     );
        System.out.println(  sessionPostDto.getMacAddress()     );
        System.out.println(  newSession.getMacAddress()     );
        System.out.println(  newSession.getMacAddress()     );
        return newSession;
    }

}
