package cz.cvut.fit.kvasvojt.sinis.modules.session.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.SessionAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.session.repository.SessionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SessionService extends AbstractRecordableEntityService<Session> {
    private final SessionRepository sessionRepository;
    private final PortService portService;
    private final DeviceService deviceService;


    public SessionService(SessionRepository sessionRepository, PortService portService, DeviceService deviceService) {
        this.sessionRepository = sessionRepository;
        this.portService = portService;
        this.deviceService = deviceService;
    }

    @Override
    protected RecordableEntityJpaRepository<Session, Long> getRepository() {
        return this.sessionRepository;
    }


    public Iterable<Session> getByMemberId(Long idMember) {
        return sessionRepository.findByMemberId(idMember);
    }

    public Iterable<Session> getByDeviceId(Long idMember) {
        return sessionRepository.findByDeviceId(idMember);
    }


    @Override
    public Session create(Session session) {

        for (SessionAddress sessionAddress : session.getAddresses()) {
            sessionAddress.setSession(session);
        }

        return super.create(session);
    }

    public Page<Session> findFiltered(
            Pageable pageable,
            Long idMember,
            Long deviceId,
            LocalDateTime sessionStart,
            LocalDateTime sessionStop,
            String macAddress,
            int sessionId

    ) {
        return sessionRepository.findFiltered(
                pageable,
                idMember,
                deviceId,
                sessionStart,
                sessionStop,
                macAddress,
                sessionId
        );

    }

    public Port portMapping(Session session) {
        return portService.getPortByNameAndSwitch(session.getPortName(), session.getSwitchName());
    }

    public Device deviceMapping(Session session) {
        return deviceService.getByMacAddress(session.getMacAddress());
    }
}
