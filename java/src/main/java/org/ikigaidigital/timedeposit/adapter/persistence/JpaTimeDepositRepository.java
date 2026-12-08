package org.ikigaidigital.timedeposit.adapter.persistence;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;
import org.ikigaidigital.timedeposit.application.TimeDepositRepository;
import org.ikigaidigital.timedeposit.application.Withdrawal;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
class JpaTimeDepositRepository implements TimeDepositRepository {
    private final TimeDepositJpaRepository deposits;
    private final WithdrawalJpaRepository withdrawals;

    JpaTimeDepositRepository(TimeDepositJpaRepository deposits, WithdrawalJpaRepository withdrawals) {
        this.deposits = deposits;
        this.withdrawals = withdrawals;
    }

    @Override
    public List<TimeDeposit> findAll() {
        return deposits.findAll().stream()
                .map(e -> new TimeDeposit(e.id, e.planType, e.balance.doubleValue(),
                        e.openedDate, e.lastInterestAppliedDate))
                .toList();
    }

    @Override
    public Map<Integer, List<Withdrawal>> findWithdrawalsByDepositId() {
        return withdrawals.findAll().stream()
                .map(e -> new Withdrawal(e.id, e.timeDepositId, e.amount, e.date))
                .collect(Collectors.groupingBy(Withdrawal::timeDepositId));
    }

    @Override
    public void saveAll(List<TimeDeposit> updated) {
        for (TimeDeposit d : updated) {
            TimeDepositEntity e = deposits.findById(d.getId()).orElseThrow();
            e.balance = BigDecimal.valueOf(d.getBalance()).setScale(2, RoundingMode.HALF_UP);
            e.lastInterestAppliedDate = d.getLastInterestAppliedDate();
        }
    }
}
