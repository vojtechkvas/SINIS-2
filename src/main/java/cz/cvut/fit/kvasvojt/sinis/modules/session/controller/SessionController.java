package cz.cvut.fit.kvasvojt.sinis.modules.session.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.session.business.SessionService;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.modules.session.dto.SessionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.session.dto.SessionResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.Collection;

@Tag(name = "Session")
@RestController
public class SessionController extends AbstractModelMapperController<Session, SessionResponseDto, SessionCreateDto> {


    private final SessionService sessionService;

    SessionController(ModelMapper modelMapper, SessionService sessionService) {
        super(modelMapper);
        this.sessionService = sessionService;
    }

    @Operation(
            summary = "Get all sessions",
            description = "This endpoint return all sessions."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/sessions")

    @Parameter(name = "idMember", description = "The ID of the Member to filter", example = "{{idMember}}")
    @Parameter(name = "idDevice", description = "The ID of the Device to filter", example = "{{idDevice}}")
    @Parameter(name = "sessionStart", description = "Session Start to filter", example = "2000-01-01T00:00:00")
    @Parameter(name = "sessionStop", description = "Session Stop to filter", example = "3000-01-01T00:00:00")
    @Parameter(name = "macAddress", description = "MAC address to filter", example = "9E-55-98-2F-C4-24")
    @Parameter(name = "sessionId", description = "session ID to filter", example = "1")
    @Parameter(name = "ipv4Address", description = "Address ipv4 filter", example = "10.1.1.1")
    @Parameter(name = "ipv6Address", description = "Address ipv6 filter", example = "c000:4fdb:4124:9fc8:27fb:b3ae:e04a:f901")

    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public Collection<SessionResponseDto> getAll(
            @RequestParam(required = false) Long idMember,
            @RequestParam(required = false) Long idDevice,
            @RequestParam(defaultValue = "2000-01-01T00:00:00") LocalDateTime sessionStart,
            @RequestParam(defaultValue = "3000-01-01T00:00:00") LocalDateTime sessionStop,
            @RequestParam(required = false) String macAddress,
            @RequestParam(defaultValue = "-1") @Min(-1) int sessionId,
            @RequestParam(required = false) String ipv4Address,
            @RequestParam(required = false) String ipv6Address
    ) {

        if (ipv4Address != null && !isIPv4(ipv4Address)) {
            throw new IllegalArgumentException("Invalid ipv4Address : " + ipv4Address);
        }

        if (ipv6Address != null && !isIPv6(ipv4Address)) {
            throw new IllegalArgumentException("Invalid ipv6Address : " + ipv6Address);
        }


        Iterable<Session> sessionList = sessionService.findFiltered(
                idMember,
                idDevice,
                sessionStart,
                sessionStop,
                macAddress,
                sessionId,
                ipv4Address,
                ipv6Address
        );

        return convertManyToDTO(sessionList);
    }

    @Operation(
            summary = "Create sessions",
            description = "Create sessions and link it to device if it is possible."
    )
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/sessions")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<SessionResponseDto> create(@Validated @RequestBody SessionCreateDto sessionCreateDto, @AuthenticationPrincipal Member loginMember) {

        Session newSession = convertToEntity(sessionCreateDto, loginMember);
        newSession = this.sessionService.create(newSession);

        return new ResponseEntity<>(convertToDto(newSession), HttpStatus.CREATED);
    }


    public static boolean isIPv4(String input) {
        try {
            InetAddress inetAddress = InetAddress.getByName(input);
            return (inetAddress instanceof Inet4Address) && inetAddress.getHostAddress().equals(input);
        } catch (UnknownHostException ex) {
            return false;
        }
    }

    public static boolean isIPv6(String input) {
        try {
            InetAddress inetAddress = InetAddress.getByName(input);
            return (inetAddress instanceof Inet6Address);
        } catch (UnknownHostException ex) {
            return false;
        }
    }

    @Override
    protected Class<Session> getEntityClass() {
        return Session.class;
    }

    @Override
    protected Class<SessionResponseDto> getDtoClass() {
        return SessionResponseDto.class;
    }

    protected Session convertToEntity(SessionCreateDto sessionCreateDto, Member loginMember) {
        Session newSession = convertToEntity(sessionCreateDto);
        newSession.setCreatedBy(loginMember);
        newSession.setDevice(sessionService.deviceMapping(newSession));
        newSession.setPort(sessionService.portMapping(newSession));
        return newSession;
    }
}
