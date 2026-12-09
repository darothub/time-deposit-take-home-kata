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

    /**
     * Credits one month of interest to every deposit not yet credited for that month.
     * The returned count is the number of deposits whose interest period was consumed, meaning the
     * calculator stamped them with {@code asOfDate}. That is not the same as "balance changed": a
     * tiny balance can earn interest that rounds to 0.00, which still consumes the month.
     *
     * @throws FutureAsOfDateException if {@code asOfDate} is later than today
     */
    @Transactional
    public int updateBalances(LocalDate asOfDate) {
        if (asOfDate.isAfter(LocalDate.now())) {
            throw new FutureAsOfDateException("asOfDate must not be in the future");
        }
        List<TimeDeposit> due = repository.findAllForUpdate().stream()
                .filter(d -> d.canApplyInterest(asOfDate))
                .toList();
        calculator.updateBalance(due, asOfDate);
        List<TimeDeposit> credited = due.stream()
                .filter(d -> d.wasCreditedOn(asOfDate))
                .toList();
        repository.saveAll(credited);
        return credited.size();
    }
}
