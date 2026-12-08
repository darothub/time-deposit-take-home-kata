package org.ikigaidigital.timedeposit.application;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;

import java.util.List;
import java.util.Map;

/** Outbound port: how the application reads and writes deposits. */
public interface TimeDepositRepository {
    List<TimeDeposit> findAll();

    Map<Integer, List<Withdrawal>> findWithdrawalsByDepositId();

    void saveAll(List<TimeDeposit> deposits);
}
