package cz.cvut.fit.kvasvojt.sinis.modules.printer.repository;

import lombok.Data;

@Data
public class TransactionSums {
    private int creditSum;
    private int bonusCreditSum;

    public TransactionSums(Long creditSum, Long bonusCreditSum) {
        this.creditSum = (creditSum != null) ? creditSum.intValue() : 0;
        this.bonusCreditSum = (bonusCreditSum != null) ? bonusCreditSum.intValue() : 0;

    }

}
