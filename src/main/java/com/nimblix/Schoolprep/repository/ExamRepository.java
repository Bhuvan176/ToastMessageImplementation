package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblix.Schoolprep.entity.Exam;
@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {}
