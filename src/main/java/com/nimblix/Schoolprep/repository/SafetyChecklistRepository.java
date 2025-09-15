package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblix.Schoolprep.entity.SafetyChecklist;

@Repository
public interface SafetyChecklistRepository extends JpaRepository<SafetyChecklist, Long> {

}
