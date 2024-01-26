package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "address")
public class Address implements EntityWithId{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_address")
    private Long idAddress;

    @ManyToOne
    @JoinColumn(name = "id_country", referencedColumnName = "id_country", nullable = false)
    private Country country;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;


    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "street", nullable = false, length = 100)
    private String street;

    @Column(name = "street_number", nullable = false, length = 20)
    private String streetNumber;




    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false)
    private Date createdAt;

    @ManyToOne
    @JoinColumn(name = "created_by", referencedColumnName = "id_member", nullable = false)
    private Member createdBy;

    @Column(name = "created_comment", nullable = false, length = 256)
    private String createdComment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deleted_at", nullable = true)
    private Date deletedAt;

    @ManyToOne
    @JoinColumn(name = "deleted_by", referencedColumnName = "id_member", nullable = true)
    private Member deletedBy;

    @Column(name = "deleted_comment", nullable = true, length = 256)
    private String deletedComment;



    public Address(Country country, String city, String street, String streetNumber,
                   Member createdBy, String createdComment, Member deletedBy, String deletedComment) {
        this.country = country;
        this.city = city;
        this.street = street;
        this.streetNumber = streetNumber;
        this.createdAt = new Date();
        this.createdBy = createdBy;
        this.createdComment = createdComment;
        this.deletedAt = new Date();
        this.deletedBy = deletedBy;
        this.deletedComment = deletedComment;
    }

    public Address() {
        this.createdAt = new Date();

    }

    public Long getId() {
        return idAddress;
    }

    /**
     * An exception indicating problem related to existence of an entity.
     */
    public static class EntityStateException extends RuntimeException {
        public EntityStateException() {
        }

        public <E> EntityStateException(E entity) {
            super("Illegal state of entity " + entity);
        }
    }
}
