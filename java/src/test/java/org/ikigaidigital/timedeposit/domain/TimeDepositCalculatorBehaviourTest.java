package org.ikigaidigital.timedeposit.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class TimeDepositCalculatorBehaviourTest {
    private static final LocalDate OPENED = LocalDate.of(2024, 1, 1);
    private final TimeDepositCalculator calculator = new TimeDepositCalculator();

    private TimeDeposit run(String plan, double balance, int ageDays) {
        TimeDeposit deposit = new TimeDeposit(1, plan, balance, OPENED);
        calculator.updateBalance(List.of(deposit), OPENED.plusDays(ageDays));
        return deposit;
    }

    @Test
    void basicEarnsOnePercentAfter30Days() {
        TimeDeposit d = run("basic", 1000.00, 31);
        assertThat(d.getBalance()).isCloseTo(1000.83, within(0.001));
        assertThat(d.getLastInterestAppliedDate()).isEqualTo(LocalDate.of(2024, 2, 1));
    }

    @Test
    void basicEarnsNothingAt30Days() {
        TimeDeposit d = run("basic", 1000.00, 30);
        assertThat(d.getBalance()).isEqualTo(1000.00);
        assertThat(d.getLastInterestAppliedDate()).isNull();
    }

    @Test
    void studentEarnsThreePercentUpTo365Days() {
        assertThat(run("student", 1200.00, 365).getBalance()).isCloseTo(1203.00, within(0.001));
    }

    @Test
    void studentEarnsNothingAt366Days() {
        assertThat(run("student", 1200.00, 366).getBalance()).isEqualTo(1200.00);
    }

    @Test
    void premiumEarnsFivePercentAfter45Days() {
        assertThat(run("premium", 10000.00, 46).getBalance()).isCloseTo(10041.67, within(0.001));
    }

    @Test
    void premiumEarnsNothingAt45Days() {
        assertThat(run("premium", 10000.00, 45).getBalance()).isEqualTo(10000.00);
    }

    @Test
    void unknownPlanEarnsNothing() {
        TimeDeposit d = run("gold", 500.00, 400);
        assertThat(d.getBalance()).isEqualTo(500.00);
        assertThat(d.getLastInterestAppliedDate()).isNull();
    }
}
