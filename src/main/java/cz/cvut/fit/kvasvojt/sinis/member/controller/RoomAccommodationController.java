package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoomAccommodationService;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.RoomAccommodationResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class RoomAccommodationController extends AbstractDeleteAndMemberController<RoomAccommodation, RoomAccommodationResponseDto, CreatedCreateDto> {


    private final RoomAccommodationService roomAccommodationService;
    private final RoomService roomService;
    private final MemberService memberService;


    public RoomAccommodationController(RoomAccommodationService roomAccommodationService, RoomService roomService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roomAccommodationService = roomAccommodationService;
        this.roomService = roomService;
        this.memberService = memberService;
    }


    @Override
    @GetMapping("/members/{memberId}/room-accommodations")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public Iterable<RoomAccommodationResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/rooms/{roomId}/room-accommodations")
    public ResponseEntity<?> create(@RequestBody CreatedCreateDto createdCreateDto, @PathVariable Long memberId, @PathVariable Long roomId, @AuthenticationPrincipal Member loginMember) {

        RoomAccommodation newRoomAccommodation = convertToEntity(createdCreateDto, loginMember, memberId, roomId);

        newRoomAccommodation = roomAccommodationService.create(newRoomAccommodation);

        return new ResponseEntity<>(convertToDto(newRoomAccommodation), HttpStatus.CREATED);
    }


    @Override
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    @PatchMapping(value = "/room-accommodations/{roomAccommodationId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long roomAccommodationId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, roomAccommodationId, loginMember);
    }

    protected RoomAccommodation convertToEntity(CreatedCreateDto createdCreateDto, Member loginMember, Long memberId, Long roomId) {

        Member member = this.memberService.getEntityById(memberId);

        Room room = this.roomService.getEntityById(roomId);

        RoomAccommodation newRoomAccommodation = convertToEntity(createdCreateDto);
        newRoomAccommodation.setCreatedBy(loginMember);
        newRoomAccommodation.setMember(member);
        newRoomAccommodation.setRoom(room);

        return newRoomAccommodation;
    }


    @Override
    protected AbstractDeletedAndMemberService<RoomAccommodation> getService() {
        return roomAccommodationService;
    }

    @Override
    protected Class<RoomAccommodation> getEntityClass() {
        return RoomAccommodation.class;
    }

    @Override
    protected Class<RoomAccommodationResponseDto> getDtoClass() {
        return RoomAccommodationResponseDto.class;
    }
}
