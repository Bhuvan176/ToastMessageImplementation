package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimblix.Schoolprep.entity.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
	Maintenance save(Maintenance maintenance);

}
