package org.ikigaidigital.timedeposit.application;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;

import java.util.List;
import java.util.Map;

/** Outbound port: how the application reads and writes deposits. */
public interface TimeDepositRepository {
    List<TimeDeposit> findAll();

    /** Reads every deposit under a write lock held until the surrounding transaction ends. */
    List<TimeDeposit> findAllForUpdate();

    Map<Integer, List<Withdrawal>> findWithdrawalsByDepositId();

    void saveAll(List<TimeDeposit> deposits);
}
