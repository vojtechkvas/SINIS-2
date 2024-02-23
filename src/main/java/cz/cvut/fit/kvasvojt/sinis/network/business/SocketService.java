package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import cz.cvut.fit.kvasvojt.sinis.network.repository.SocketRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class SocketService extends AbstractDeleteService<Socket> {

    private final SocketRepository socketRepository;

    public SocketService(SocketRepository socketRepository) {
        this.socketRepository = socketRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Socket, Long> getRepository() {
        return this.socketRepository;
    }

    public Iterable<Socket> getAllByDeletion(boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return socketRepository.findDeleted();
        }
        return socketRepository.findNotDeleted();
    }

    @Override
    public Socket create(Socket e) {

        if (this.socketRepository.existActiveSocket(e.getRoom(), e.getName())) {
            throw new AttributeOfEntityTakenException("Switch already exist with name: " + e.getName());
        }

        return super.create(e);
    }
}
