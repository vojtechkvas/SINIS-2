package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Socket;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.SocketRepository;
import org.springframework.stereotype.Service;

@Service
public class SocketService extends AbstractDeleteService<Socket> {

    private final SocketRepository socketRepository;

    public SocketService(SocketRepository socketRepository) {
        this.socketRepository = socketRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<Socket, Long> getRepository() {
        return this.socketRepository;
    }


    @Override
    public Socket create(Socket e) {

        if (this.socketRepository.existActiveSocket(e.getRoom(), e.getName())) {
            throw new AttributeOfEntityTakenException("Socket already exist with name: " + e.getName());
        }

        return super.create(e);
    }
}
