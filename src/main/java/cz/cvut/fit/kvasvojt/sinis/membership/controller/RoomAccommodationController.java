package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoomAccommodationService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoomAccommodationGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoomAccommodationController extends AbstractDeleteController<RoomAccommodation, RoomAccommodationGetDto, CreatedPostDto> {


    private final RoomAccommodationService roomAccommodationService;
    private final RoomService roomService;
    private final MemberService memberService;


    public RoomAccommodationController(RoomAccommodationService roomAccommodationService, RoomService roomService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roomAccommodationService = roomAccommodationService;
        this.roomService = roomService;
        this.memberService = memberService;
    }


    @GetMapping("/members/{memberId}/room-accommodations")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    Iterable<RoomAccommodationGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(roomAccommodationService.getByMemberId(memberId, isNotDeleted));
    }


    @PostMapping("/members/{memberId}/rooms/{roomId}/room-accommodations")
    public ResponseEntity<?> create(@RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long roomId, @AuthenticationPrincipal Member loginMember) {

        RoomAccommodation newRoomAccommodation = convertToEntity(createdPostDto, loginMember, memberId, roomId);

        newRoomAccommodation = roomAccommodationService.create(newRoomAccommodation);

        return new ResponseEntity<>(convertToDto(newRoomAccommodation), HttpStatus.CREATED);
    }


    @Override
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    @PatchMapping(value = "/room-accommodations/{roomAccommodationId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long roomAccommodationId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, roomAccommodationId, loginMember);
    }

    protected RoomAccommodation convertToEntity(CreatedPostDto createdPostDto, Member loginMember, Long memberId, Long roomId) {

        Member member = this.memberService.getEntityById(memberId);

        Room room = this.roomService.getEntityById(roomId);

        RoomAccommodation newRoomAccommodation = convertToEntity(createdPostDto);
        newRoomAccommodation.setCreatedBy(loginMember);
        newRoomAccommodation.setMember(member);
        newRoomAccommodation.setRoom(room);

        return newRoomAccommodation;
    }


    @Override
    protected AbstractDeletedService<RoomAccommodation> getService() {
        return roomAccommodationService;
    }

    @Override
    protected Class<RoomAccommodation> getEntityClass() {
        return RoomAccommodation.class;
    }

    @Override
    protected Class<RoomAccommodationGetDto> getDtoClass() {
        return RoomAccommodationGetDto.class;
    }
}
