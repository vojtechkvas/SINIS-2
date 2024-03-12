package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository.EmailSinisAliasRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class EmailSinisAliasService extends AbstractDeletedService<EmailSinisAlias> {

    private final EmailSinisAliasRepository emailSinisAliasRepository;


    public EmailSinisAliasService(EmailSinisAliasRepository emailSinisAliasRepository) {

        this.emailSinisAliasRepository = emailSinisAliasRepository;
    }


    @Override
    protected CreatedDeletedJpaRepository<EmailSinisAlias, Long> getRepository() {
        return this.emailSinisAliasRepository;
    }

    public Iterable<EmailSinisAlias> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return emailSinisAliasRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return emailSinisAliasRepository.findByMemberId(memberId);
        }
    }


    public EmailSinisAlias create(EmailSinisAlias e) {

        if (emailSinisAliasRepository.existsByEmail(e.getEmail())) {
            throw new AttributeOfEntityTakenException("Email is already taken.");
        }
        return super.create(e);
    }
}
