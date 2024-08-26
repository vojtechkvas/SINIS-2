package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.PortRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class PortService extends AbstractDeleteService<Port> {

    private final PortRepository portRepository;


    public PortService(PortRepository portRepository) {
        this.portRepository = portRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<Port, Long> getRepository() {
        return this.portRepository;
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
