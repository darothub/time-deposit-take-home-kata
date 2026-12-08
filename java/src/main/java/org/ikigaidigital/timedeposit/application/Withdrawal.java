package org.ikigaidigital.timedeposit.application;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Withdrawal(int id, int timeDepositId, BigDecimal amount, LocalDate date) {
}
