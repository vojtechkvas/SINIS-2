package cz.cvut.fit.kvasvojt.sinis.printer.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MemberDoesNotHaveValidMembershipException;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.ResourceUse;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.PrintRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionSums;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class PrintService extends AbstractService<Print> {

    private final PrintRepository printRepository;
    private final TransactionService transactionService;
    private final ResourceService resourceService;
    private final ResourceUseService resourceUseService;
    private final MemberService memberService;
    private final MembershipTypeService membershipTypeService;


    public PrintService(PrintRepository printRepository, TransactionService transactionService, ResourceService resourceService, ResourceUseService resourceUseService, MemberService memberService, MembershipTypeService membershipTypeService) {
        this.printRepository = printRepository;
        this.transactionService = transactionService;
        this.resourceService = resourceService;
        this.resourceUseService = resourceUseService;
        this.memberService = memberService;
        this.membershipTypeService = membershipTypeService;
    }

    @Override
    protected JpaRepository<Print, Long> getRepository() {
        return this.printRepository;
    }


    @Transactional
    public Print create(Member loginMember, PrintCreateDto printCreateDto) {

        if (!membershipTypeService.getCurrentValidMembershipTypes(loginMember).contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {
            throw new MemberDoesNotHaveValidMembershipException("Member has to own " + MembershipTypeEnum.BASIC_MEMBERSHIP);
        }


        Member member = memberService.getValidEntityById(printCreateDto.getIdMember());

        TransactionSums balance = transactionService.getBalanceOfMember(member);

        HashMap<PrinterResourceEnum, Resource> resources = getResources(printCreateDto);

        double price = -calculatePrice(resources, printCreateDto);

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

        Print print = new Print(printCreateDto.isBothSides(), transaction);

        print = this.create(print);

        saveResourceUse(resources, printCreateDto, print);

        return print;
    }

    public void saveResourceUse(HashMap<PrinterResourceEnum, Resource> resources, PrintCreateDto printCreateDto, Print print) {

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
            resourceUseService.create(resourceUse);
        }
    }


    public double calculatePrice(HashMap<PrinterResourceEnum, Resource> resource, PrintCreateDto printCreateDto) {

        double price = 0;

        if (resource.containsKey(PrinterResourceEnum.A3)) {
            price += resource.get(PrinterResourceEnum.A3).getPrice() * printCreateDto.getPages();
        } else {
            price += resource.get(PrinterResourceEnum.A4).getPrice() * printCreateDto.getPages();
        }

        price += resource.get(PrinterResourceEnum.CYAN).getPrice() * printCreateDto.getCoverageCyan();
        price += resource.get(PrinterResourceEnum.BLACK).getPrice() * printCreateDto.getCoverageBlack();
        price += resource.get(PrinterResourceEnum.MAGENTA).getPrice() * printCreateDto.getCoverageMagenta();
        price += resource.get(PrinterResourceEnum.YELLOW).getPrice() * printCreateDto.getCoverageYellow();

        return price;
    }


    public HashMap<PrinterResourceEnum, Resource> getResources(PrintCreateDto printCreateDto) {

        Resource cyan = resourceService.getCurrentType(PrinterResourceEnum.CYAN);
        Resource black = resourceService.getCurrentType(PrinterResourceEnum.BLACK);
        Resource magenta = resourceService.getCurrentType(PrinterResourceEnum.MAGENTA);
        Resource yellow = resourceService.getCurrentType(PrinterResourceEnum.YELLOW);
        Resource a3 = resourceService.getCurrentType(PrinterResourceEnum.A3);
        Resource a4 = resourceService.getCurrentType(PrinterResourceEnum.A4);


        HashMap<PrinterResourceEnum, Resource> hashMap = new HashMap<>();

        hashMap.put(PrinterResourceEnum.CYAN, cyan);
        hashMap.put(PrinterResourceEnum.BLACK, black);
        hashMap.put(PrinterResourceEnum.MAGENTA, magenta);
        hashMap.put(PrinterResourceEnum.YELLOW, yellow);

        if (printCreateDto.getPaperResource() == PrinterResourceEnum.A3) {
            hashMap.put(PrinterResourceEnum.A3, a3);
        } else {
            hashMap.put(PrinterResourceEnum.A4, a4);
        }

        return hashMap;
    }

    public Iterable<Print> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return printRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return printRepository.findByMemberId(idMember);
        }
    }
}
