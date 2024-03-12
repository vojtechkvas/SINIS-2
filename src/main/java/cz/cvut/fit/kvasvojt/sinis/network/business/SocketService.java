package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import cz.cvut.fit.kvasvojt.sinis.network.repository.SocketRepository;
import org.springframework.stereotype.Service;

@Service
public class SocketService extends AbstractDeletedService<Socket> {

    private final SocketRepository socketRepository;

    public SocketService(SocketRepository socketRepository) {
        this.socketRepository = socketRepository;
    }

    @Override
    protected CreatedDeletedJpaRepository<Socket, Long> getRepository() {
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
