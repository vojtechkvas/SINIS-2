package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;
import java.util.stream.Collectors;

@Data
@Entity
@Table(name = "member")
public class Member implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_member")
    private Long idMember;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "member")
    private List<Address> addresses;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_birth_place")
    private BirthPlace birthPlace;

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

    @Column(name = "identity_check_by", nullable = true)
    private Integer identityCheckBy;

    @Column(name = "password", nullable = true, length = 256)
    private String password;

    @Column(name = "active_mail", nullable = false, unique = true, length = 50)
    private String activeMail;

    @Column(name = "note", nullable = false, length = 256)
    private String note;

    @Column(name = "date_agreement_ends", nullable = true)
    private Date dateAgreementEnds;

    @Column(name = "preferred_lang", nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private PreferredLangEnum preferredLang;

    @Column(name = "created_at", nullable = false)
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deletion_request_at", nullable = true)
    private Date deletionRequestAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "deletion_request_by", referencedColumnName = "id_member", nullable = true)
    private Member deletionRequestBy;

    @Column(name = "deletion_request_comment", nullable = true, length = 256)
    private String deletionRequestomment;


    public Member() {
        this.createdAt = new Date();
    }

    @Override
    public Long getId() {
        return this.idMember;
    }

/*
    public List<Role> getRoles() {



        return roleAssignments.stream()
                .filter(roleAssignment -> roleAssignment.getDeletedAt() == null)
                .map(RoleAssignment::getRole)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {


     //  return Collections.singletonList(new SimpleGrantedAuthority("MEMBER"));


        System.out.println(" getRoles()");
        getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getType().getValue()))
                .collect(Collectors.toList());
        System.out.println("EEE getRoles()");



        return getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getType().getValue()))
                .collect(Collectors.toList());
    }
*/
  //  @Override
    public String getUsername() {
        return getActiveMail();
    }

  //  @Override
    public boolean isAccountNonExpired() {
        return deletionRequestAt == null && deletionRequestBy == null && deletionRequestomment == null;
    }

  //  @Override
    public boolean isAccountNonLocked() {
        return false;
    }

  //  @Override
    public boolean isCredentialsNonExpired() {
        return false;
    }

  //  @Override
    public boolean isEnabled() {
        return false;
    }

    public Member(String firstName,
                  String middleName,
                  String lastName,
                  Boolean identityCheck,
                  Integer identityCheckBy,
                  String activeMail,
                  String note,
                  PreferredLangEnum preferredLang) {

        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.identityCheck = identityCheck;
        this.identityCheckBy = identityCheckBy;
        this.activeMail = activeMail;
        this.note = note;
        this.preferredLang = preferredLang;

        this.createdAt = new Date();
    }

}