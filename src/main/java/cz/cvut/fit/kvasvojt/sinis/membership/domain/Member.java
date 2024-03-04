package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberEntityListener;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.Where;
import org.hibernate.annotations.WhereJoinTable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Data
@Entity
@Table(name = "member", uniqueConstraints = @UniqueConstraint(name = "unique_active_email_constraint", columnNames = "active_email"))
@EntityListeners(MemberEntityListener.class)
public class Member implements EntityWithId, UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_member")
    private Long idMember;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<Address> addresses;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<BlockMembership> blockMemberships;


    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<RoomAccommodation> roomAccommodations;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<EmailSinisAlias> emailSinisAlias;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<AssociateFaculty> associateFaculties;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<Device> devices;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<Transaction> transactions;

//    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<FitnessCard> fitnessCards;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<StuffAssignment> stuffAssignments;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<Membership> memberships;



    @ManyToOne
    @JoinColumn(name = "id_country", referencedColumnName = "id_country", nullable = false)
    private Country country;

    @Column(name = "first_name", nullable = false, length = 30)
    private String firstName;

    @Column(name = "middle_name", nullable = false, length = 30)
    private String middleName;

    @Column(name = "last_name", nullable = false, length = 30)
    private String lastName;

    @Column(name = "identity_check", nullable = false)
    private Boolean identityCheck;

    @ManyToOne
    @JoinColumn(name = "identity_check_by")
    private Member identityCheckBy;

    @Column(name = "identity_check_at")
    private LocalDateTime identityCheckAt;

    @Column(name = "password", nullable = false, length = 256)
    private String password;

    @Column(name = "active_email", nullable = false, unique = true, length = 50)
    private String activeEmail;

    @Column(name = "note", nullable = false, length = 256)
    private String note;

    @Column(name = "preferred_lang", nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private PreferredLangEnum preferredLang;

    @Column(name = "birth_city", nullable = false)
    private String birthCity;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deletion_request_at")
    private LocalDateTime deletionRequestAt;

    @ManyToOne
    @ToString.Exclude
    @JoinColumn(name = "deletion_request_by", referencedColumnName = "id_member")
    private Member deletionRequestBy;

    @Column(name = "deletion_request_comment", length = 256)
    private String deletionRequestComment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "will_be_delete_at")
    private LocalDateTime willBeDeleteAt;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "role_assignment",
            joinColumns = @JoinColumn(name = "id_member"),
            inverseJoinColumns = @JoinColumn(name = "id_role"))
    @Where(clause = "r1_0.deleted_at IS NULL AND r1_0.deleted_by IS NULL AND r1_0.deleted_comment IS NULL")
    private Set<Role> roles = new HashSet<>();


    public Member() {
        this.createdAt = LocalDateTime.now();
    }

    public void deleteRequest(
            Member deletionRequestBy,
            String deletionRequestComment,
            LocalDateTime willBeDeleteAt
    ) {
        this.willBeDeleteAt = willBeDeleteAt;
        this.deletionRequestAt = LocalDateTime.now();
        this.deletionRequestBy = deletionRequestBy;
        this.deletionRequestComment = deletionRequestComment;
    }

    public boolean isDeleted() {
        return !(this.deletionRequestAt == null && this.deletionRequestBy == null && this.deletionRequestComment == null && this.willBeDeleteAt == null);
    }


    public boolean hasRole(RoleTypeEnum roleTypeEnum) {

        return getAuthorities().parallelStream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authority -> authority.equals(roleTypeEnum.getValue()));
    }

    @Override
    public Long getId() {
        return this.idMember;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        Set<SimpleGrantedAuthority> setSimpleGrantedAuthority = getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getType().getValue()))
                .collect(Collectors.toSet());

        setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_MEMBER.getValue()));

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_GOD_ADMIN))) {
            setSimpleGrantedAuthority.addAll(Arrays.stream(RoleTypeEnum.values())
                    .map(role -> new SimpleGrantedAuthority(role.getValue()))
                    .collect(Collectors.toSet()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS.getValue()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS.getValue()));
        }
        System.out.println(setSimpleGrantedAuthority);
        return setSimpleGrantedAuthority;
    }

    @Override
    public String getUsername() {
        return getActiveEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return deletionRequestAt == null && deletionRequestBy == null && deletionRequestComment == null;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Member(String firstName,
                  String middleName,
                  String lastName,
                  Boolean identityCheck,
                  Member identityCheckBy,
                  String activeEmail,
                  String note,
                  PreferredLangEnum preferredLang,
                  String birthCity,
                  Country country
    ) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.identityCheck = identityCheck;
        this.identityCheckBy = identityCheckBy;
        this.activeEmail = activeEmail;
        this.note = note;
        this.preferredLang = preferredLang;
        this.birthCity = birthCity;
        this.country = country;

        this.createdAt = LocalDateTime.now();
    }

    @PrePersist
    public void enforceDeleteConstraint() {
        if (!((deletionRequestAt == null && deletionRequestBy == null && deletionRequestComment == null && willBeDeleteAt == null) ||
                (deletionRequestAt != null && deletionRequestBy != null && deletionRequestComment != null && willBeDeleteAt == null))) {
            throw new IllegalStateException("Invalid delete state: Either all delete fields should be null or all should have values.");
        }
        if (!((identityCheck == false && identityCheckBy == null && identityCheckAt == null) ||
                (identityCheck == true && identityCheckBy != null && identityCheckAt != null))) {
            throw new IllegalStateException("Invalid identity check state: Either all identityCheck fields should be null or all should have values.");
        }
    }
}