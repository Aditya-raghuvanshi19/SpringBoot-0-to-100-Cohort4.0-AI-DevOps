package com.week3.hospitalManagementSystem.repositories;

import com.week3.hospitalManagementSystem.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}