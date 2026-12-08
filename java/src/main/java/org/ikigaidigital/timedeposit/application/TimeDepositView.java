package org.ikigaidigital.timedeposit.application;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;

import java.util.List;

/** A deposit together with its withdrawals, which the domain class does not carry. */
public record TimeDepositView(TimeDeposit deposit, List<Withdrawal> withdrawals) {
}
