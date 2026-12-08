package org.ikigaidigital.timedeposit.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface WithdrawalJpaRepository extends JpaRepository<WithdrawalEntity, Integer> {
}
