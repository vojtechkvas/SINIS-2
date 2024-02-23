package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.network.repository.PortRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class PortService extends AbstractDeleteService<Port> {

    private final PortRepository portRepository;


    public PortService(PortRepository portRepository) {
        this.portRepository = portRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Port, Long> getRepository() {
        return this.portRepository;
    }

    public Iterable<Port> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return portRepository.findDeleted();
        } else {
            return portRepository.findNotDeleted();
        }
    }

    public Iterable<Port> getAllByDeletion(boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return portRepository.findDeleted();
        }
        return portRepository.findNotDeleted();
    }

    @Override
    public Port create(Port e) {

        if (this.portRepository.existActivePortBySwitch(e.getSwitchEntity(), e.getName())) {
            throw new EntityAlreadyAssignedException("Switch already owns port with name: " + e.getName());
        }

        Optional<Port> activePort = this.portRepository.findByActiveSocket(e.getSocket());
        if (activePort.isPresent()) {
            throw new EntityAlreadyAssignedException("Socket already has assigned port: " + activePort.get().getName());
        }

        return super.create(e);
    }

    public Port getPortByNameAndSwitch(String portName, String switchName) {
        return portRepository.findPortByNameAndSwitch(portName, switchName);
    }
}
