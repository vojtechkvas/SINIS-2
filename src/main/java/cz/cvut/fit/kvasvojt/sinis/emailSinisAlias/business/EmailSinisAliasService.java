package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository.EmailSinisAliasRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class EmailSinisAliasService extends AbstractDeleteService<EmailSinisAlias> {

    private final EmailSinisAliasRepository emailSinisAliasRepository;


    public EmailSinisAliasService(EmailSinisAliasRepository emailSinisAliasRepository) {

        this.emailSinisAliasRepository = emailSinisAliasRepository;
    }


    @Override
    protected MyInterfaceDeleteJpaRepository<EmailSinisAlias, Long> getRepository() {
        return this.emailSinisAliasRepository;
    }

    public Iterable<EmailSinisAlias> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return emailSinisAliasRepository.findDeleted();
        } else {
            return emailSinisAliasRepository.findNotDeleted();
        }
    }

    public Iterable<EmailSinisAlias> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return emailSinisAliasRepository.findByMemberIdDeleted(memberId);
        } else {
            return emailSinisAliasRepository.findByMemberIdNotDeleted(memberId);
        }
    }


    public EmailSinisAlias create(EmailSinisAlias e) {


        if (emailSinisAliasRepository.existsByEmail(e.getEmail())) {
            throw new AttributeOfEntityTakenException("Email is already taken.");
        }


        return super.create(e);
    }
}
