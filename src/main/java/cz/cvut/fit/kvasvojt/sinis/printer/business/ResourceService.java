package cz.cvut.fit.kvasvojt.sinis.printer.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PriceForPrinterResourceHasGapException;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ResourceService extends AbstractDeleteService<Resource> {

    private final ResourceRepository resourceRepository;


    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Resource, Long> getRepository() {
        return this.resourceRepository;
    }

    public Iterable<Resource> getAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return resourceRepository.findDeleted();
        } else {
            return resourceRepository.findNotDeleted();
        }
    }

    @Override
    public Resource delete(Member login, String comment, Resource entity) {

        if (!isPossibleToDelete(entity)) {
            throw new PriceForPrinterResourceHasGapException();
        }

        return super.delete(login, comment, entity);
    }

    public boolean isPossibleToDelete(Resource resourceInput) {

        List<Resource> resourceList = resourceRepository.findPossibleDeleteByTypeAndResource(resourceInput.getType(), resourceInput);
        LocalDateTime furthestCovered = LocalDateTime.now();

        for (Resource resource : resourceList) {
            if (furthestCovered.isAfter(resource.getPriceBegin())) {
                furthestCovered = furthestCovered.isBefore(resource.getPriceEnd()) ? resource.getPriceEnd() : furthestCovered;
            } else {
                return false;
            }
        }

        if (furthestCovered.isBefore(LocalDateTime.of(2100, 1, 1, 0, 0))) {
            return false;
        }

        return true;
    }

    public Resource getCurrentType(PrinterResourceEnum type) {
        return resourceRepository.findCurrentType(type).orElseThrow(
                () -> new MyEntityNotFoundException("Current printer resources " + type.getValue() + " does not have price.")
        );
    }
}
