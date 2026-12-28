package com.week3.hospitalManagementSystem.repositories;

import com.week3.hospitalManagementSystem.entities.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}