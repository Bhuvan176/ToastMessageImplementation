package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimblix.Schoolprep.entity.Finance;

public interface FinanceRepository extends JpaRepository<Finance, Long> {

	Finance save(Finance finance);

}
