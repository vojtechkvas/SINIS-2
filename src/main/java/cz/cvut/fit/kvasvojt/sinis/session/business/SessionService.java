package cz.cvut.fit.kvasvojt.sinis.session.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.FailToSaveOrInsertInDatabaseException;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.session.repository.SessionRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
public class SessionService extends AbstractService<Session> {
    private final SessionRepository blockMembershipRepository;

    private final PortService portService;
    private final DeviceService deviceService;


    public SessionService(SessionRepository blockMembershipRepository, PortService portService, DeviceService deviceService) {
        this.blockMembershipRepository = blockMembershipRepository;
        this.portService = portService;
        this.deviceService = deviceService;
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

        //    Port port = portMapping(session);

        //  Device device = deviceMapping(session);


        return blockMembershipRepository.insertSession(

                session.getCreatedAt(),
                session.getCreatedBy().getId(),
                session.getCreatedComment(),


                session.getSessionStart(),
                session.getSessionStop(),
                session.getMacAddress(),
                session.getRadius(),
                session.getIpv4(),
                session.getIpv6()

        ).orElseThrow(() -> new FailToSaveOrInsertInDatabaseException("Failed to insert session"));


    }


    public Port portMapping(Session session) {
        return portService.getPortByNameAndSwitch(session.getPostName(), session.getSwitchName());
    }

    public Device deviceMapping(Session session) {

        return deviceService.getDeviceByMacAndIpv4AndIpv6(session.getMacAddress(), session.getIpv4(), session.getIpv6());

    }
}
