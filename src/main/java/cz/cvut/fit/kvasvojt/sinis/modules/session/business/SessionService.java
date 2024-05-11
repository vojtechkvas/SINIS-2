package cz.cvut.fit.kvasvojt.sinis.modules.session.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.SessionAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.session.repository.SessionRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SessionService extends AbstractService<Session> {
    private final SessionRepository sessionRepository;
    private final PortService portService;
    private final DeviceService deviceService;


    public SessionService(SessionRepository sessionRepository, PortService portService, DeviceService deviceService) {
        this.sessionRepository = sessionRepository;
        this.portService = portService;
        this.deviceService = deviceService;
    }

    @Override
    protected JpaRepository<Session, Long> getRepository() {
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

        Session newSession = super.create(session);

        return newSession;
    }

    public Iterable<Session> findFiltered(
            Long idMember,
            Long deviceId,
            LocalDateTime sessionStart,
            LocalDateTime sessionStop,
            String macAddress,
            int sessionId,
            String ipv4Address,
            String ipv6Address

    ) {

        return sessionRepository.findFiltered(
                idMember,
                deviceId,
                sessionStart,
                sessionStop,
                macAddress,
                sessionId,
                ipv4Address,
                ipv6Address
        );

    }

    public Port portMapping(Session session) {
        return portService.getPortByNameAndSwitch(session.getPortName(), session.getSwitchName());
    }

    public Device deviceMapping(Session session) {
        //    return deviceService.getByMacAddressAndIpv6AndIpv4(session.getMacAddress(), session.getIpv4(), session.getIpv6());
        return deviceService.getByMacAddress(session.getMacAddress());
    }
}
