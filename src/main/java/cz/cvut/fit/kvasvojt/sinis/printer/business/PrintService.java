package cz.cvut.fit.kvasvojt.sinis.printer.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PriceForPrinterResourceHasGapException;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.PrintPostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.ResourceUse;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.PrintRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionSums;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class PrintService extends AbstractService<Print> {

    private final PrintRepository printRepository;
    private final TransactionService transactionService;
    private final ResourceService resourceService;
    private final ResourceUseService resourceUseService;


    public PrintService(PrintRepository printRepository, TransactionService transactionService, ResourceService resourceService, ResourceUseService resourceUseService) {
        this.printRepository = printRepository;
        this.transactionService = transactionService;
        this.resourceService = resourceService;
        this.resourceUseService = resourceUseService;
    }

    @Override
    protected JpaRepository<Print, Long> getRepository() {
        return this.printRepository;
    }


    @Transactional
    public Print create(Member loginMember, PrintPostDto printPostDto, Member member) {

        TransactionSums balance = transactionService.getBalanceOfMember(member);

        HashMap<PrinterResourceEnum, Resource> resources = getResources(printPostDto);

        System.out.println(resources);
        System.out.println(resources);
        System.out.println(resources);


        double price = -calculatePrice(resources, printPostDto);

        int priceInt = (int) Math.ceil(price);


        if (balance.getBonusCreditSum() + balance.getCreditSum() + priceInt < 0) {
            throw new PrinterTransactionBalanceException("Not enough credit for print.");
        }

        int bonusCredit = balance.getBonusCreditSum() + priceInt < 0 ? -balance.getBonusCreditSum() : priceInt;
        int credit = priceInt - bonusCredit;

        Transaction transaction = new Transaction(
                loginMember,
                "Print",
                member,
                credit,
                bonusCredit
        );

        transaction = transactionService.create(transaction);

        Print print = new Print(printPostDto.isBothSides(), transaction);

        print = this.create(print);

        saveResourceUse(resources, printPostDto, print);

        return print;
    }

    public void saveResourceUse(HashMap<PrinterResourceEnum, Resource> resources, PrintPostDto printPostDto, Print print) {

        List<ResourceUse> resourceUseList = new ArrayList<>();

        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.CYAN), printPostDto.getCoverageCyan()));
        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.BLACK), printPostDto.getCoverageBlack()));
        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.MAGENTA), printPostDto.getCoverageMagenta()));
        resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.YELLOW), printPostDto.getCoverageYellow()));

        if (resources.containsKey(PrinterResourceEnum.A3)) {
            resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.A3), printPostDto.getPages()));
        } else {
            resourceUseList.add(new ResourceUse(print, resources.get(PrinterResourceEnum.A4), printPostDto.getPages()));
        }

        for (ResourceUse resourceUse : resourceUseList) {
            resourceUseService.create(resourceUse);
        }
    }


    public double calculatePrice(HashMap<PrinterResourceEnum, Resource> resource, PrintPostDto printPostDto) {

        double price = 0;

        if (resource.containsKey(PrinterResourceEnum.A3)) {
            price += resource.get(PrinterResourceEnum.A3).getPrice() * printPostDto.getPages();
        } else {
            price += resource.get(PrinterResourceEnum.A4).getPrice() * printPostDto.getPages();
        }

        price += resource.get(PrinterResourceEnum.CYAN).getPrice() * printPostDto.getCoverageCyan();
        price += resource.get(PrinterResourceEnum.BLACK).getPrice() * printPostDto.getCoverageBlack();
        price += resource.get(PrinterResourceEnum.MAGENTA).getPrice() * printPostDto.getCoverageMagenta();
        price += resource.get(PrinterResourceEnum.YELLOW).getPrice() * printPostDto.getCoverageYellow();

        return price;
    }


    public HashMap<PrinterResourceEnum, Resource> getResources(PrintPostDto printPostDto) {

        Optional<Resource> cyan = resourceService.getCurrentType(PrinterResourceEnum.CYAN);
        Optional<Resource> black = resourceService.getCurrentType(PrinterResourceEnum.BLACK);
        Optional<Resource> magenta = resourceService.getCurrentType(PrinterResourceEnum.MAGENTA);
        Optional<Resource> yellow = resourceService.getCurrentType(PrinterResourceEnum.YELLOW);
        Optional<Resource> a3 = resourceService.getCurrentType(PrinterResourceEnum.A3);
        Optional<Resource> a4 = resourceService.getCurrentType(PrinterResourceEnum.A4);

        if (cyan.isEmpty() || black.isEmpty() || magenta.isEmpty() || yellow.isEmpty() || a3.isEmpty() || a4.isEmpty()) {
            throw new PriceForPrinterResourceHasGapException("Current printer resources does not have price.");
        }

        HashMap<PrinterResourceEnum, Resource> hashMap = new HashMap<>();

        hashMap.put(PrinterResourceEnum.CYAN, cyan.get());
        hashMap.put(PrinterResourceEnum.BLACK, black.get());
        hashMap.put(PrinterResourceEnum.MAGENTA, magenta.get());
        hashMap.put(PrinterResourceEnum.YELLOW, yellow.get());

        if (printPostDto.getPaperResource() == PrinterResourceEnum.A3) {
            hashMap.put(PrinterResourceEnum.A3, a3.get());
        } else {
            hashMap.put(PrinterResourceEnum.A4, a4.get());
        }

        return hashMap;
    }

    public Iterable<Print> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return printRepository.findByMemberIdDeleted(memberId);
        } else {
            return printRepository.findByMemberIdNotDeleted(memberId);
        }
    }

}
