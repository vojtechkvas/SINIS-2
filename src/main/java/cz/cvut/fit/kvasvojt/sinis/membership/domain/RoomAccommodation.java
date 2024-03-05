package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "room_accommodation")
public class RoomAccommodation extends CreatedDeleted implements EntityWithId {

    @Id
    @Column(name = "id_room_accommodation")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRoomAccommodation;

    @JsonIgnore
    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "id_room")
    private Room room;


    public RoomAccommodation(Member createdBy,
                             String createdComment,
                             Member member,
                             Room room
    ) {
        super(createdBy, createdComment);
        this.member = member;
        this.room = room;
    }

    public RoomAccommodation() {
        super();
    }

    @Override
    public Long getId() {
        return this.idRoomAccommodation;
    }
}
