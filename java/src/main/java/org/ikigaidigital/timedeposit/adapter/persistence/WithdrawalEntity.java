package org.ikigaidigital.timedeposit.adapter.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "withdrawals")
class WithdrawalEntity {
    @Id
    @Column(name = "id")
    Integer id;
    @Column(name = "timeDepositId", nullable = false)
    Integer timeDepositId;
    @Column(name = "amount", nullable = false)
    BigDecimal amount;
    @Column(name = "date", nullable = false)
    LocalDate date;

    protected WithdrawalEntity() {
    }
}
