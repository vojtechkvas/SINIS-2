package cz.cvut.fit.kvasvojt.sinis.modules.member.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.*;
import cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.PreferredLangEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.repository.MemberEntityListener;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.*;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.*;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.StuffAssignment;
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
    private Collection<Address> addresses;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private Collection<BlockAccess> blockAccesses;


    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private Collection<RoomAccommodation> roomAccommodations;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "member")
    private Collection<EmailSinisAlias> emailSinisAliases;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private Collection<AssociateFaculty> associateFaculties;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private Collection<Device> devices;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member", fetch = FetchType.EAGER)
    private Collection<RoleAssignment> roleAssignments;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member", fetch = FetchType.EAGER)
    private Collection<Language> languages;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<Transaction> transactions;


    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<FitnessCard> fitnessCards;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<Vote> votes;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<Candidate> candidates;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<Commissar> commissars;


    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<StuffAssignment> stuffAssignments;

    @ToString.Exclude
    @OneToMany(mappedBy = "member")
    private Collection<Membership> memberships;


    @ManyToOne
    @JoinColumn(name = "id_country", referencedColumnName = "id_country", nullable = false)
    private Country country;

    @Column(name = "first_name", nullable = false, length = 256)
    private String firstName;

    @Column(name = "middle_name", nullable = false, length = 256)
    private String middleName;

    @Column(name = "last_name", nullable = false, length = 256)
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

    @Column(name = "active_email", nullable = false, length = 256)
    private String activeEmail;

    @Column(name = "note", nullable = false, length = 256)
    private String note;


    @Column(name = "birth_city", nullable = false, length = 256)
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


    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Election> electionsCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Commissar> commissarsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<OfflineVotes> offlineVotesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Candidate> candidatesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<BlockDevice> blockDevicesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Switch> switchesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Port> portsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Socket> socketsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Device> deviceCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Resource> resourceCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Transaction> transactionsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<PaymentAbstract> paymentAbstractsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<PaymentMapping> paymentMappingsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<PaymentMembershipForgiveness> paymentMembershipForgivenessesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<RoleAssignment> roleAssignmentsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<RoomAccommodation> roomAccommodationsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Address> addressesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<BlockAccess> blockMembershipsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<AssociateFaculty> associateFacultiesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<EmailSinisAlias> emailSinisAliasesCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<FitnessCard> fitnessCardsCreated;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<StuffAssignment> stuffAssignmentsCreated;


    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Election> electionsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Commissar> commissarsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<OfflineVotes> offlineVotesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Candidate> candidatesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<BlockDevice> blockDevicesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Switch> switchesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Port> portsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Socket> socketsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Device> deviceDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Resource> resourceDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Transaction> transactionsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<PaymentAbstract> paymentAbstractsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<PaymentMapping> paymentMappingsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<PaymentMembershipForgiveness> paymentMembershipForgivenessesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<RoleAssignment> roleAssignmentsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<RoomAccommodation> roomAccommodationsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<Address> addressesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<BlockAccess> blockMembershipsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<AssociateFaculty> associateFacultiesDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<EmailSinisAlias> emailSinisAliasDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<FitnessCard> fitnessCardsDeletedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletedBy")
    private Collection<StuffAssignment> StuffAssignmentsDeletedBy;


    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Vote> voteOnlyCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<Session> sessionOnlyCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "createdBy")
    private Collection<GymAccessLog> gymAccessLogOnlyCreatedBy;

    @ToString.Exclude
    @OneToMany(mappedBy = "identityCheckBy")
    private Collection<Member> membersIdentityCheck;

    @ToString.Exclude
    @OneToMany(mappedBy = "deletionRequestBy")
    private Collection<Member> membersDeletionRequest;

    @ToString.Exclude
    @OneToMany(mappedBy = "updatedBy")
    private Collection<Semester> membersUpdatedBy;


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

    public PreferredLangEnum getPreferredLanguage() {

        if (getLanguages() == null) {
            return PreferredLangEnum.CZ;
        }

        Optional<Language> maxCreatedAtLanguage = getLanguages().stream()
                .filter(language -> language.getDeletedAt() == null)
                .max(Comparator.comparing(Language::getCreatedAt));

        return maxCreatedAtLanguage.map(Language::getPreferredLanguage).orElse(PreferredLangEnum.CZ);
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