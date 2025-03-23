package cz.cvut.fit.kvasvojt.sinis.modules.printer.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.ResourceUse;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.ResourceUseRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ResourceUseService extends AbstractService<ResourceUse> {

    private final ResourceUseRepository resourceUseRepository;

    public ResourceUseService(ResourceUseRepository resourceUseRepository) {
        this.resourceUseRepository = resourceUseRepository;
    }

    public void saveResourceUse(Map<PrinterResourceEnum, Resource> resources, PrintCreateDto printCreateDto, Print print) {

        List<ResourceUse> resourceUseList = new ArrayList<>();

        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.CYAN), printCreateDto.getCoverageCyan()));
        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.BLACK), printCreateDto.getCoverageBlack()));
        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.MAGENTA), printCreateDto.getCoverageMagenta()));
        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.YELLOW), printCreateDto.getCoverageYellow()));

        if (resources.containsKey(PrinterResourceEnum.A3)) {
            resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.A3), printCreateDto.getPages()));
        } else {
            resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.A4), printCreateDto.getPages()));
        }

        for (ResourceUse resourceUse : resourceUseList) {
            this.create(resourceUse);
        }
    }


    @Override
    protected IdJpaRepository<ResourceUse, Long> getRepository() {
        return this.resourceUseRepository;
    }

}
