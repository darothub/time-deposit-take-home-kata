package org.ikigaidigital.timedeposit.adapter.persistence;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;
import org.ikigaidigital.timedeposit.application.TimeDepositRepository;
import org.ikigaidigital.timedeposit.application.Withdrawal;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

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
        return deposits.findAll(Sort.by("id")).stream()
                .map(TimeDepositMapper::toDomain)
                .toList();
    }

    @Override
    public List<TimeDeposit> findAllForUpdate() {
        return deposits.findAllForUpdate().stream()
                .map(TimeDepositMapper::toDomain)
                .toList();
    }

    @Override
    public Map<Integer, List<Withdrawal>> findWithdrawalsByDepositId() {
        return withdrawals.findAll(Sort.by("id")).stream()
                .map(TimeDepositMapper::toDomain)
                .collect(Collectors.groupingBy(Withdrawal::timeDepositId));
    }

    @Override
    public void saveAll(List<TimeDeposit> updated) {
        for (TimeDeposit d : updated) {
            TimeDepositMapper.updateEntity(deposits.findById(d.getId()).orElseThrow(), d);
        }
    }
}
