package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository.EmailSinisAliasRepository;
import org.springframework.stereotype.Service;

@Service
public class EmailSinisAliasService extends AbstractDeletedAndMemberService<EmailSinisAlias> {

    private final EmailSinisAliasRepository emailSinisAliasRepository;

    public EmailSinisAliasService(EmailSinisAliasRepository emailSinisAliasRepository) {
        this.emailSinisAliasRepository = emailSinisAliasRepository;
    }


    @Override
    protected CreatedDeletedAndMemberJpaRepository<EmailSinisAlias, Long> getRepository() {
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
}
