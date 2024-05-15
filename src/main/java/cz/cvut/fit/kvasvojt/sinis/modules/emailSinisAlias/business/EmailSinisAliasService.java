package cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.business.exception.MemberNeedsActiveEmailAliasException;
import cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.repository.EmailSinisAliasRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import org.springframework.stereotype.Service;

@Service
public class EmailSinisAliasService extends AbstractMemberService<EmailSinisAlias> {

    private final EmailSinisAliasRepository emailSinisAliasRepository;

    public EmailSinisAliasService(EmailSinisAliasRepository emailSinisAliasRepository) {
        this.emailSinisAliasRepository = emailSinisAliasRepository;
    }


    @Override
    protected MemberRecordJpaRepository<EmailSinisAlias, Long> getRepository() {
        return this.emailSinisAliasRepository;
    }

    public Iterable<EmailSinisAlias> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return emailSinisAliasRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return emailSinisAliasRepository.findByMemberId(idMember);
        }
    }


    public EmailSinisAlias create(EmailSinisAlias e) {
        if (emailSinisAliasRepository.existsByEmail(e.getEmail())) {
            throw new AttributeOfEntityTakenException("Email is already taken.");
        }
        return super.create(e);
    }


    @Override
    public EmailSinisAlias delete(Member login, String comment, EmailSinisAlias entity) {

        if (entity.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }

        if (emailSinisAliasRepository.numberOfActiveEmailSinisAlias(entity.getMember()) <= 1) {
            throw new MemberNeedsActiveEmailAliasException("Member needs at least 1 active sinis email alias.");
        }

        return super.delete(login, comment, entity);
    }

    public EmailSinisAlias create(Member member) {

        int counter = 1;
        while (emailSinisAliasRepository.existsByEmail(createEmail(member, counter))) {
            counter++;
        }
        EmailSinisAlias emailSinisAlias = new EmailSinisAlias();
        emailSinisAlias.setEmail(createEmail(member, counter));
        emailSinisAlias.setMember(member);
        emailSinisAlias.setCreatedComment("Default created by system");
        return create(emailSinisAlias);
    }

    public String createEmail(Member member, int number) {
        String stringNumber = String.valueOf(number);

        if (number == 1) {
            stringNumber = "";
        }

        return (member.getFirstName() + "." + member.getLastName() + stringNumber + "@sin.cvut.cz").replace(" ", "_");
    }
}
