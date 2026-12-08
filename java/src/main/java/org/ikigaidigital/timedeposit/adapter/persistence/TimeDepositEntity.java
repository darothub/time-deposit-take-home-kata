package org.ikigaidigital.timedeposit.adapter.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "timeDeposits")
class TimeDepositEntity {
    @Id
    @Column(name = "id")
    Integer id;
    @Column(name = "planType", nullable = false)
    String planType;
    @Column(name = "openedDate", nullable = false)
    LocalDate openedDate;
    @Column(name = "lastInterestAppliedDate")
    LocalDate lastInterestAppliedDate;
    @Column(name = "balance", nullable = false)
    BigDecimal balance;

    protected TimeDepositEntity() {
    }
}
