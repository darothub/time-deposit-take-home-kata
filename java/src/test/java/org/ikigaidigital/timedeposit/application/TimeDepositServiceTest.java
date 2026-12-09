package org.ikigaidigital.timedeposit.application;

import org.ikigaidigital.timedeposit.domain.TimeDeposit;
import org.ikigaidigital.timedeposit.domain.TimeDepositCalculator;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TimeDepositServiceTest {
    private static class FakeRepository implements TimeDepositRepository {
        final List<TimeDeposit> stored;
        final List<TimeDeposit> saved = new ArrayList<>();

        FakeRepository(TimeDeposit... deposits) {
            stored = List.of(deposits);
        }

        public List<TimeDeposit> findAll() { return stored; }
        public List<TimeDeposit> findAllForUpdate() { return stored; }
        public Map<Integer, List<Withdrawal>> findWithdrawalsByDepositId() { return Map.of(); }
        public void saveAll(List<TimeDeposit> deposits) { saved.addAll(deposits); }
    }

    @Test
    void interestThatRoundsToZeroStillConsumesThePeriodAndIsCounted() {
        LocalDate asOf = LocalDate.of(2024, 3, 1);
        TimeDeposit tiny = new TimeDeposit(1, "basic", 0.10, LocalDate.of(2024, 1, 1));
        FakeRepository repository = new FakeRepository(tiny);

        int updated = new TimeDepositService(repository, new TimeDepositCalculator()).updateBalances(asOf);

        assertEquals(1, updated);
        assertEquals(0.10, tiny.getBalance());
        assertEquals(asOf, tiny.getLastInterestAppliedDate());
        assertEquals(List.of(tiny), repository.saved);
    }
}
