package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblix.Schoolprep.entity.FuelLog;

@Repository
public interface FuelLogRepository extends JpaRepository<FuelLog, Long> {

}
