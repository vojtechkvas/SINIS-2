package cz.cvut.fit.kvasvojt.sinis.modules.printer.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.exception.PriceForPrinterResourceHasGapException;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ResourceService extends AbstractDeleteService<Resource> {

    private final ResourceRepository resourceRepository;


    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<Resource, Long> getRepository() {
        return this.resourceRepository;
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

        LocalDateTime dateEnd = LocalDateTime.of(2100, 1, 1, 0, 0);
        LocalDateTime furthestCovered = LocalDateTime.now();

        for (Resource resource : resourceList) {

            if (furthestCovered.isAfter(dateEnd)) {
                return true;
            }

            if (furthestCovered.isAfter(resource.getPriceBegin())) {
                furthestCovered = furthestCovered.isBefore(resource.getPriceEnd()) ? resource.getPriceEnd() : furthestCovered;
            } else {
                return false;
            }
        }

        if (furthestCovered.isBefore(dateEnd)) {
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
