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

import java.net.InetAddress;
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


    public Iterable<Session> getByMemberId(Long memberId) {
        return sessionRepository.findByMemberId(memberId);
    }

    public Iterable<Session> getByDeviceId(Long memberId) {
        return sessionRepository.findByDeviceId(memberId);
    }


    @Override
    public Session create(Session session) {

        return sessionRepository.insertSession(
                session.getCreatedAt(),
                session.getCreatedBy().getId() == null ? null : session.getCreatedBy().getId(),
                session.getCreatedComment(),
                session.getSessionStart(),
                session.getSessionStop(),
                session.getMacAddress(),
                session.getRadius(),
                session.getIpv4(),
                session.getIpv6(),
                session.getDevice() == null ? null : session.getDevice().getIdDevice(),
                session.getPort() == null ? null : session.getPort().getIdPort()

        ).orElseThrow(() -> new FailToSaveOrInsertInDatabaseException("Failed to insert session"));
    }

    public Iterable<Session> findFiltered(
            Long memberId,
            Long deviceId,
            LocalDateTime sessionStart,
            LocalDateTime sessionStop,
            String macAddress,
            int radius,
            InetAddress ipv4Address,
            InetAddress ipv6Address

    ) {

        System.out.println(memberId);
        System.out.println(deviceId);
        System.out.println(sessionStart);
        System.out.println(sessionStop);
        System.out.println(macAddress);
        System.out.println(radius);
        System.out.println(ipv4Address);
        System.out.println(ipv6Address);

        return sessionRepository.findFiltered(
                memberId,
                deviceId,
                sessionStart,
                sessionStop,
                macAddress,
                radius,
                ipv4Address,
                ipv6Address
        );

    }

    public Port portMapping(Session session) {
        return portService.getPortByNameAndSwitch(session.getPostName(), session.getSwitchName());
    }

    public Device deviceMapping(Session session) {
        return deviceService.getByMacAddressAndIpv6AndIpv4(session.getMacAddress(), session.getIpv4(), session.getIpv6());
    }
}
