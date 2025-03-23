package cz.cvut.fit.kvasvojt.sinis.modules.printer.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MemberDoesNotHaveValidMembershipException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Print;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.PrintCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.PrintRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.TransactionSums;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.Map;

@Service
public class PrintService extends AbstractService<Print> {

    private final PrintRepository printRepository;
    private final TransactionService transactionService;
    private final ResourceService resourceService;
    private final ResourceUseService resourceUseService;

    private final MembershipTypeService membershipTypeService;


    public PrintService(PrintRepository printRepository, TransactionService transactionService, ResourceService resourceService, ResourceUseService resourceUseService, MembershipTypeService membershipTypeService) {
        this.printRepository = printRepository;
        this.transactionService = transactionService;
        this.resourceService = resourceService;
        this.resourceUseService = resourceUseService;
        this.membershipTypeService = membershipTypeService;
    }

    @Override
    protected IdJpaRepository<Print, Long> getRepository() {
        return this.printRepository;
    }


    @Transactional
    public Print create(Member loginMember, PrintCreateDto printCreateDto) {

        if (!membershipTypeService.getCurrentValidMembershipTypes(loginMember).contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {
            throw new MemberDoesNotHaveValidMembershipException("Member has to own " + MembershipTypeEnum.BASIC_MEMBERSHIP);
        }

        TransactionSums balance = transactionService.getBalanceOfMember(loginMember);

        Map<PrinterResourceEnum, Resource> resources = getResources(printCreateDto);

        double price = calculatePrice(resources, printCreateDto);

        int priceInt = -(int) Math.ceil(price);

        Transaction transaction = createTransaction(loginMember, balance, priceInt);

        transaction = transactionService.create(transaction);

        Print print = new Print(printCreateDto.isBothSides(), transaction);

        print = this.create(print);

        resourceUseService.saveResourceUse(resources, printCreateDto, print);

        return print;
    }

    private Transaction createTransaction(Member loginMember, TransactionSums balance, int priceInt) {
        if ((balance.getBonusCreditSum() + balance.getCreditSum() + priceInt) < 0) {
            throw new PrinterTransactionBalanceException("Not enough credit for print.");
        }

        int bonusCredit = balance.getBonusCreditSum() + priceInt < 0 ? -balance.getBonusCreditSum() : priceInt;
        int credit = priceInt - bonusCredit;

        return new Transaction(
                loginMember,
                "Print",
                loginMember,
                credit,
                bonusCredit
        );
    }


    public double calculatePrice(Map<PrinterResourceEnum, Resource> resource, PrintCreateDto printCreateDto) {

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


    public Map<PrinterResourceEnum, Resource> getResources(PrintCreateDto printCreateDto) {

        Resource cyan = resourceService.getCurrentType(PrinterResourceEnum.CYAN);
        Resource black = resourceService.getCurrentType(PrinterResourceEnum.BLACK);
        Resource magenta = resourceService.getCurrentType(PrinterResourceEnum.MAGENTA);
        Resource yellow = resourceService.getCurrentType(PrinterResourceEnum.YELLOW);
        Resource a3 = resourceService.getCurrentType(PrinterResourceEnum.A3);
        Resource a4 = resourceService.getCurrentType(PrinterResourceEnum.A4);


        Map<PrinterResourceEnum, Resource> enumMap = new EnumMap<>(PrinterResourceEnum.class);

        enumMap.put(PrinterResourceEnum.CYAN, cyan);
        enumMap.put(PrinterResourceEnum.BLACK, black);
        enumMap.put(PrinterResourceEnum.MAGENTA, magenta);
        enumMap.put(PrinterResourceEnum.YELLOW, yellow);

        if (printCreateDto.getPaperResource() == PrinterResourceEnum.A3) {
            enumMap.put(PrinterResourceEnum.A3, a3);
        } else {
            enumMap.put(PrinterResourceEnum.A4, a4);
        }

        return enumMap;
    }

    public Iterable<Print> getByMemberId(Long idMember, boolean isNotDeleted) {
        if (isNotDeleted) {
            return printRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return printRepository.findByMemberId(idMember);
        }
    }
}
