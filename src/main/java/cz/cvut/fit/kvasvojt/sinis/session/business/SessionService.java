package cz.cvut.fit.kvasvojt.sinis.session.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.session.business.exception.FailToSaveOrInsertInDatabase;
import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.session.repository.SessionRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SessionService extends AbstractService<Session> {
    private final SessionRepository blockMembershipRepository;

    public SessionService(SessionRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected JpaRepository<Session, Long> getRepository() {
        return this.blockMembershipRepository;
    }

  /*
    public Iterable<Session> readByMemberId(Long memberId) {
        return blockMembershipRepository.findByMemberId(memberId);
    }

    public Iterable<Session> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        System.out.println( "isDeletionRequested" );
        if (isDeletionRequested){
            return blockMembershipRepository.findByMemberIdDeleted(memberId);
        }else {
            return blockMembershipRepository.findByMemberIdNotDeleted(memberId);
        }
    }


    public Session delete(Member login, String comment, Session blockMembership) {
        blockMembership.delete(login, comment);
        blockMembership = getRepository().save(blockMembership);

        return blockMembership;
    }
    */

    @Override
    public Session create(Session session) {

        return    blockMembershipRepository.insertSession(

                session.  getCreatedAt(),
                session.  getCreatedBy().getId(),
                session.  getCreatedComment(),


                session.getSessionStart(),
                session. getSessionStop(),
                session. getMacAddress(),
                session.getRadius(),
                session. getIpv4(),
                session. getIpv6()

        ).orElseThrow(() -> new FailToSaveOrInsertInDatabase("Failed to insert session"));


    }
}
