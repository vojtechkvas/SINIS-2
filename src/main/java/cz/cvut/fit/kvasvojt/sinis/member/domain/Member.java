package cz.cvut.fit.kvasvojt.sinis.member.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.election.domain.*;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.PreferredLangEnum;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.member.repository.MemberEntityListener;
import cz.cvut.fit.kvasvojt.sinis.network.domain.*;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.*;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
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
public class Member implements Identifiable, UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_member")
    private Long idMember;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<Address> addresses;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<BlockAccess> blockAccesses;


    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<RoomAccommodation> roomAccommodations;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "member")
    private List<EmailSinisAlias> emailSinisAliases;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<AssociateFaculty> associateFaculties;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<Device> devices;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member", fetch = FetchType.EAGER)
    private List<RoleAssignment> roleAssignments;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<Transaction> transactions;


    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<FitnessCard> fitnessCards;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<Vote> votes;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<Candidate> candidates;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private List<Commissar> commissars;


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
    @JoinColumn(name = "identity_check_by", referencedColumnName = "id_member")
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

    @Column(name = "created_at", nullable = false, updatable = false)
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

    /////////////////////////////////////////////////////


    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Election> electionsCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Commissar> commissarsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<OfflineVotes> offlineVotesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Candidate> candidatesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<BlockDevice> blockDevicesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Switch> switchesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Port> portsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Socket> socketsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Device> deviceCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Resource> resourceCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Transaction> transactionsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<PaymentAbstract> paymentAbstractsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<PaymentMapping> paymentMappingsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<PaymentMembershipForgiveness> paymentMembershipForgivenessesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<RoleAssignment> roleAssignmentsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<RoomAccommodation> roomAccommodationsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Address> addressesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<BlockAccess> blockMembershipsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<AssociateFaculty> associateFacultiesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<EmailSinisAlias> emailSinisAliasesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<FitnessCard> fitnessCardsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<StuffAssignment> stuffAssignmentsCreated;

    ///////////////////////////////////////////////////////////
    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Election> electionsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Commissar> commissarsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<OfflineVotes> offlineVotesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Candidate> candidatesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<BlockDevice> blockDevicesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Switch> switchesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Port> portsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Socket> socketsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Device> deviceDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Resource> resourceDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Transaction> transactionsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<PaymentAbstract> paymentAbstractsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<PaymentMapping> paymentMappingsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<PaymentMembershipForgiveness> paymentMembershipForgivenessesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<RoleAssignment> roleAssignmentsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<RoomAccommodation> roomAccommodationsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<Address> addressesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<BlockAccess> blockMembershipsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<AssociateFaculty> associateFacultiesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<EmailSinisAlias> emailSinisAliasDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<FitnessCard> fitnessCardsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<StuffAssignment> StuffAssignmentsDeletedBy;

    ////////////////////////


    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Vote> voteOnlyCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<Session> sessionOnlyCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<GymAccessLog> gymAccessLogOnlyCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "identityCheckBy")
    private List<Member> membersIdentityCheck;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletionRequestBy")
    private List<Member> membersDeletionRequest;

    @ToString.Exclude
    @OneToMany(mappedBy = "updatedBy")
    private List<Semester> membersUpdatedBy;

/*

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private List<? extends Created> createdByList;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private List<? extends RecordableDeleteEntity> createdByList;
*/


    public Member() {
        this.createdAt = LocalDateTime.now();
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
        return this.deletionRequestAt != null || this.willBeDeleteAt != null;
    }

    public boolean isIdentityCheck() {
        return this.identityCheck;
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

    public Set<Role> getRoles() {

        return getRoleAssignments().stream()
                .filter(roleAssignment -> roleAssignment.getDeletedAt() == null)
                .map(RoleAssignment::getRole)
                .collect(Collectors.toSet());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        Set<SimpleGrantedAuthority> setSimpleGrantedAuthority = new HashSet<>();

        if (this.isDeleted()) {
            return setSimpleGrantedAuthority;
        }

        setSimpleGrantedAuthority = getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getType().getValue()))
                .collect(Collectors.toSet());

        if (this.isIdentityCheck() && !this.isDeleted()) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_MEMBER.getValue()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_GOD_ADMIN))) {
            setSimpleGrantedAuthority.addAll(Arrays.stream(RoleTypeEnum.values())
                    .map(role -> new SimpleGrantedAuthority(role.getValue()))
                    .collect(Collectors.toSet()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_NET_ADMIN.getValue()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_GYM_ADMIN.getValue()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.ROLE_NET_ADMIN))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority(RoleTypeEnum.ROLE_REGISTRAR.getValue()));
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

    @PrePersist
    public void enforceDeleteConstraint() {
        if (!((deletionRequestAt == null && deletionRequestBy == null && deletionRequestComment == null && willBeDeleteAt == null) ||
                (deletionRequestAt != null && deletionRequestBy != null && deletionRequestComment != null && willBeDeleteAt == null) ||
                (deletionRequestAt != null && deletionRequestBy == null && deletionRequestComment != null && willBeDeleteAt == null))) {
            throw new IllegalStateException("Invalid delete state: Either all delete fields should be null or all should have values.");
        }

        if (!((identityCheck == false && identityCheckBy == null && identityCheckAt == null) ||
                (identityCheck == true && identityCheckAt != null))) {
            throw new IllegalStateException("Invalid identity check state: Either all identityCheck fields should be null or all should have values.");
        }
    }
}