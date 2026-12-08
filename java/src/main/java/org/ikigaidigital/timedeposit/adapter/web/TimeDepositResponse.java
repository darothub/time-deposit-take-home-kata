package org.ikigaidigital.timedeposit.adapter.web;

import org.ikigaidigital.timedeposit.application.TimeDepositView;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

public record TimeDepositResponse(int id, String planType, BigDecimal balance, LocalDate openedDate,
                                  LocalDate lastInterestAppliedDate, List<WithdrawalResponse> withdrawals) {

    public record WithdrawalResponse(int id, int timeDepositId, BigDecimal amount, LocalDate date) {
    }

    static TimeDepositResponse from(TimeDepositView view) {
        var d = view.deposit();
        return new TimeDepositResponse(d.getId(), d.getPlanType(),
                BigDecimal.valueOf(d.getBalance()).setScale(2, RoundingMode.HALF_UP),
                d.getOpenedDate(), d.getLastInterestAppliedDate(),
                view.withdrawals().stream()
                        .map(w -> new WithdrawalResponse(w.id(), w.timeDepositId(), w.amount(), w.date()))
                        .toList());
    }
}
