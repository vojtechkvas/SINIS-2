package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoomAccommodationGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
public class RoomAccommodationController extends AbstractController<RoomAccommodation, RoomAccommodationGetDto, CreatedPostDto> {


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
   // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<RoomAccommodationGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(roomAccommodationService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/rooms/{roomId}/room-accommodations")

    public ResponseEntity<?> create(@RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long roomId, @AuthenticationPrincipal Member loginMember) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Optional<Room> roomOptional = this.roomService.getById(roomId);

        if (roomOptional.isEmpty()) {
            return new ResponseEntity<>("Room not found with ID: " + roomId, HttpStatus.NOT_FOUND);
        }


        RoomAccommodation newRoomAccommodation = new RoomAccommodation(loginMember, createdPostDto.getCreatedComment(), memberOptional.get(), roomOptional.get());

        newRoomAccommodation = roomAccommodationService.create(newRoomAccommodation);

        return new ResponseEntity<>(convertToDto(newRoomAccommodation), HttpStatus.CREATED);

    }

    @PatchMapping("/room-accommodations/{roomAccommodationId}")
    public ResponseEntity<?> create(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long roomAccommodationId, @AuthenticationPrincipal Member loginMember) {
        Optional<RoomAccommodation> roomAccommodationOptional = this.roomAccommodationService.getById(roomAccommodationId);

        if (roomAccommodationOptional.isEmpty()) {
            return new ResponseEntity<>("Room accommodation not found with ID: " + roomAccommodationId, HttpStatus.NOT_FOUND);
        }

        RoomAccommodation updateRoomAccommodation = roomAccommodationOptional.get();
        try {
            updateRoomAccommodation = this.roomAccommodationService.delete(loginMember, deletedPostDto.getDeletedComment(), updateRoomAccommodation);
        } catch (EntityAlreadyDeletedException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(updateRoomAccommodation), HttpStatus.OK);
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
