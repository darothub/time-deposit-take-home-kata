package org.ikigaidigital.timedeposit.domain;

import java.time.LocalDate;
import java.time.YearMonth;

public class TimeDeposit {
    private int id;
    private String planType;
    private Double balance;
    private LocalDate openedDate;
    private LocalDate lastInterestAppliedDate;

    public TimeDeposit(int id, String planType, Double balance, LocalDate openedDate) {
        this(id, planType, balance, openedDate, null);
    }

    public TimeDeposit(int id, String planType, Double balance, LocalDate openedDate,
                       LocalDate lastInterestAppliedDate) {
        this.id = id;
        this.planType = planType;
        this.balance = balance;
        this.openedDate = openedDate;
        this.lastInterestAppliedDate = lastInterestAppliedDate;
    }

    public int getId() { return id; }

    public String getPlanType() {
        return planType;
    }

    public Double getBalance() {
        return balance;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public LocalDate getLastInterestAppliedDate() {
        return lastInterestAppliedDate;
    }

    public boolean canApplyInterest(LocalDate asOfDate) {
        if (lastInterestAppliedDate == null) {
            return true;
        }
        return YearMonth.from(lastInterestAppliedDate)
                .isBefore(YearMonth.from(asOfDate));
    }

    /** True when interest was credited on exactly this date, i.e. the calculator stamped the deposit. */
    public boolean wasCreditedOn(LocalDate asOfDate) {
        return asOfDate.equals(lastInterestAppliedDate);
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void setLastInterestAppliedDate(LocalDate lastInterestAppliedDate) {
        this.lastInterestAppliedDate = lastInterestAppliedDate;
    }
}
