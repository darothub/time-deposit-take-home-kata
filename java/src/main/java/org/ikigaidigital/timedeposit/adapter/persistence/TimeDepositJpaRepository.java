package org.ikigaidigital.timedeposit.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface TimeDepositJpaRepository extends JpaRepository<TimeDepositEntity, Integer> {
}
