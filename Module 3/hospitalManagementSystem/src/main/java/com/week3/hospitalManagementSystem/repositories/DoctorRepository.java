package com.week3.hospitalManagementSystem.repositories;

import com.week3.hospitalManagementSystem.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}