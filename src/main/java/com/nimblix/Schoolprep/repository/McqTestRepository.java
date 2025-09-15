package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblix.Schoolprep.entity.McqTest;

@Repository
public interface McqTestRepository extends JpaRepository<McqTest, Long> {
	
}

