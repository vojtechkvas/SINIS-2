package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.Where;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Data
@Entity
@Table(name = "member", uniqueConstraints = @UniqueConstraint(name = "unique_active_email_constraint", columnNames = "active_email"))
public class Member implements EntityWithId, UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_member")
    private Long idMember;

    @JsonIgnore
    @ToString.Exclude
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "member")
    private List<Address> addresses;

    @ManyToOne
    @JoinColumn(name = "id_country", referencedColumnName = "id_country", nullable = false)
    private Country country;


    @JsonIgnore
    @ToString.Exclude
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RoleAssignment> roleAssignments;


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
    @Column(name = "deletion_request_at", nullable = true)
    private LocalDateTime deletionRequestAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "deletion_request_by", referencedColumnName = "id_member", nullable = true)
    private Member deletionRequestBy;

    @Column(name = "deletion_request_comment", nullable = true, length = 256)
    private String deletionRequestComment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "will_be_delete_at", nullable = true)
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

        /*
        Set<RoleTypeEnum> roleTypes = this.getAuthorities() .stream()
                .map(SimpleGrantedAuthority::getAuthority)
                .collect(Collectors.toSet());


        System.out.println("roleTypeEnum");
        System.out.println(roleTypeEnum);
        System.out.println(  getAuthorities());
        System.out.println(  getAuthorities().contains(roleTypeEnum));
        System.out.println(  getAuthorities().contains(roleTypeEnum));
        System.out.println(   getAuthorities().parallelStream()
                .map(authority -> authority.getAuthority())
                .anyMatch(authority -> authority.equals("ROLE_" +roleTypeEnum.getValue()))

        );  */
        // System.out.println(roleTypes.contains(roleTypeEnum));
        return  getAuthorities().parallelStream()
                .map(GrantedAuthority::getAuthority)
                 .anyMatch(authority -> authority.equals("ROLE_" +roleTypeEnum.getValue()));
    //    return roleTypes.contains(roleTypeEnum);
    }

    @Override
    public Long getId() {
        return this.idMember;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        Set<SimpleGrantedAuthority> setSimpleGrantedAuthority = getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getType().getValue()))
                .collect(Collectors.toSet());

        setSimpleGrantedAuthority.add(new SimpleGrantedAuthority("ROLE_MEMBER"));

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.GOD_ADMIN))) {
            setSimpleGrantedAuthority.addAll(Arrays.stream(RoleTypeEnum.values())
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getValue()))
                    .collect(Collectors.toSet()));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.HEAD_OF_NET_ADMINS))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority("ROLE_" + RoleTypeEnum.HEAD_OF_NET_ADMINS));
        }

        if (getRoles().stream().anyMatch(role -> role.getType().equals(RoleTypeEnum.HEAD_OF_GYM_ADMINS))) {
            setSimpleGrantedAuthority.add(new SimpleGrantedAuthority("ROLE_" + RoleTypeEnum.HEAD_OF_GYM_ADMINS));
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
    }
}