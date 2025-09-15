package com.nimblix.Schoolprep.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimblix.Schoolprep.entity.Driver;
@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

}
