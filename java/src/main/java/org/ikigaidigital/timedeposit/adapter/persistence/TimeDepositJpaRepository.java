package org.ikigaidigital.timedeposit.adapter.persistence;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

interface TimeDepositJpaRepository extends JpaRepository<TimeDepositEntity, Integer> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from TimeDepositEntity e order by e.id")
    List<TimeDepositEntity> findAllForUpdate();
}
