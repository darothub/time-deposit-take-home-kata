package org.ikigaidigital.timedeposit.adapter.persistence;

import org.ikigaidigital.timedeposit.application.Withdrawal;
import org.ikigaidigital.timedeposit.domain.TimeDeposit;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Converts between persistence entities and domain/application types, in both directions. */
final class TimeDepositMapper {
    private TimeDepositMapper() {
    }

    static TimeDeposit toDomain(TimeDepositEntity e) {
        return new TimeDeposit(e.id, e.planType, e.balance.doubleValue(),
                e.openedDate, e.lastInterestAppliedDate);
    }

    /** Copies the mutable fields of a domain deposit onto its managed entity. */
    static void updateEntity(TimeDepositEntity e, TimeDeposit d) {
        e.balance = BigDecimal.valueOf(d.getBalance()).setScale(2, RoundingMode.HALF_UP);
        e.lastInterestAppliedDate = d.getLastInterestAppliedDate();
    }

    static Withdrawal toDomain(WithdrawalEntity e) {
        return new Withdrawal(e.id, e.timeDepositId, e.amount, e.date);
    }
}
