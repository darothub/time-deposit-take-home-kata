package org.ikigaidigital.timedeposit.application;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;
import org.ikigaidigital.timedeposit.domain.TimeDepositCalculator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/** Inbound use cases. Delegates all interest maths to the unchanged {@link TimeDepositCalculator}. */
@Service
public class TimeDepositService {
    private final TimeDepositRepository repository;
    private final TimeDepositCalculator calculator;

    public TimeDepositService(TimeDepositRepository repository, TimeDepositCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    @Transactional(readOnly = true)
    public List<TimeDepositView> listAll() {
        var withdrawals = repository.findWithdrawalsByDepositId();
        return repository.findAll().stream()
                .map(d -> new TimeDepositView(d, withdrawals.getOrDefault(d.getId(), List.of())))
                .toList();
    }
    @Transactional
    public void updateBalances(LocalDate asOfDate) {
        List<TimeDeposit> deposits = repository.findAll();
        calculator.updateBalance(deposits, asOfDate);
        repository.saveAll(deposits);
    }
}
