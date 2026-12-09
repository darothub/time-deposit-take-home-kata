package org.ikigaidigital.timedeposit.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeDepositTest {
    private static final LocalDate OPENED = LocalDate.of(2024, 1, 1);
    private static final LocalDate AS_OF = LocalDate.of(2024, 3, 15);

    @Test
    void neverCreditedDepositCanApply() {
        assertTrue(new TimeDeposit(1, "basic", 1000.0, OPENED).canApplyInterest(AS_OF));
    }

    @Test
    void creditedOnTheSameDayCannotApply() {
        assertFalse(new TimeDeposit(1, "basic", 1000.0, OPENED, AS_OF).canApplyInterest(AS_OF));
    }

    @Test
    void creditedEarlierInTheSameMonthCannotApply() {
        assertFalse(new TimeDeposit(1, "basic", 1000.0, OPENED, LocalDate.of(2024, 3, 1)).canApplyInterest(AS_OF));
    }

    @Test
    void creditedLaterInTheSameMonthCannotApply() {
        assertFalse(new TimeDeposit(1, "basic", 1000.0, OPENED, LocalDate.of(2024, 3, 31)).canApplyInterest(AS_OF));
    }

    @Test
    void creditedInALaterMonthCannotApply() {
        assertFalse(new TimeDeposit(1, "basic", 1000.0, OPENED, LocalDate.of(2024, 4, 1)).canApplyInterest(AS_OF));
    }

    @Test
    void creditedInAnEarlierMonthCanApply() {
        assertTrue(new TimeDeposit(1, "basic", 1000.0, OPENED, LocalDate.of(2024, 2, 29)).canApplyInterest(AS_OF));
    }
}
