package com.week3.hospitalManagementSystem.repositories;

import com.week3.hospitalManagementSystem.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}