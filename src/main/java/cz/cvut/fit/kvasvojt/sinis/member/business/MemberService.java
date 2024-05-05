package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.EmailSinisAliasService;
import cz.cvut.fit.kvasvojt.sinis.member.business.exception.MemberCannotCheckIdentityException;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.repository.MemberRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class MemberService extends AbstractService<Member> {

    private final MemberRepository memberRepository;
    private final EmailSinisAliasService emailSinisAliasService;

    private final PasswordEncoder passwordEncoder;

    public MemberService(MemberRepository memberRepository, EmailSinisAliasService emailSinisAliasService, PasswordEncoder passwordEncoder) {
        this.memberRepository = memberRepository;
        this.emailSinisAliasService = emailSinisAliasService;
        this.passwordEncoder = passwordEncoder;
    }


    public boolean existsByActiveEmail(String email) {
        return this.memberRepository.existsByActiveEmail(email);
    }

    public Optional<Member> getByActiveEmail(String email) {
        return this.memberRepository.findValidMemberByActiveEmail(email);
    }

    @Override
    protected JpaRepository<Member, Long> getRepository() {
        return this.memberRepository;
    }


    public Iterable<Member> getAllMembersIdentityCheckAndDeletionCheck(boolean isIdentityCheck, boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return memberRepository.findAllMembersIdentityCheckAndDeleted(isIdentityCheck);
        } else {
            return memberRepository.findAllMembersIdentityCheckAndNotDeleted(isIdentityCheck);

        }
    }

    public Member deleteRequest(Member login, String comment, Member member) {

        if (member.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }


        LocalDateTime currentDate = LocalDate.now().atStartOfDay();
        LocalDateTime willBeDeleteAt = currentDate.plusYears(1).withMonth(10).withDayOfMonth(1);
        //      LocalDateTime willBeDeleteAt = LocalDate.now().atStartOfDay();


        member.deleteRequest(login, comment, willBeDeleteAt);
        member = memberRepository.save(member);

        return member;
    }

    public Member changePassword(String oldPassword, String newPassword, Member updateMember) {

        if (oldPassword != null) {
            // oldPassword = passwordEncoder.encode(oldPassword);

            if (!passwordEncoder.matches(oldPassword, updateMember.getPassword())) {
                throw new IllegalArgumentException("Old password is incorrect.");
            }
        }
        newPassword = passwordEncoder.encode(newPassword);
        updateMember.setPassword(newPassword);
        updateMember = memberRepository.save(updateMember);

        return updateMember;
    }

    public Iterable<Member> getMembersToDelete() {
        return memberRepository.findMembersToDelete();
    }

    public Member getValidEntityById(Long idMember) {
        return memberRepository.findByIdAndDeletionRequestAtIsNull(idMember)
                .orElseThrow(() -> new MyEntityNotFoundException("Member with id = " + idMember + " not found, because does not exist or was deleted."));

    }

    public Member getValidAndCheckMemberById(Long idMember) {
        return memberRepository.findValidAndCheckMemberById(idMember)
                .orElseThrow(() -> new MyEntityNotFoundException("Member with id = " + idMember + " not found, because does not exist or was deleted or does not have identity check."));

    }

    @Transactional
    @Override
    public Member create(Member member) {

        member = super.create(member);
        emailSinisAliasService.create(member);

        if (member.isIdentityCheck() && !hasMemberAllRequiredFieldsFilledOut(member)) {
            throw new MemberCannotCheckIdentityException("Cannot check identity, some fields are not filled out.");
        }

        return member;
    }


    @Override
    public Member update(Member member) {

        if (member.isIdentityCheck() && !hasMemberAllRequiredFieldsFilledOut(member)) {
            throw new MemberCannotCheckIdentityException("Cannot check identity, some fields are not filled out.");
        }

        return super.update(member);
    }

    private boolean hasMemberAllRequiredFieldsFilledOut(Member member) {
        return !member.getAddresses().isEmpty() && !member.getActiveEmail().isEmpty() && !member.getAssociateFaculties().isEmpty() && !member.getRoomAccommodations().isEmpty() && member.getCountry() != null;
    }

}

