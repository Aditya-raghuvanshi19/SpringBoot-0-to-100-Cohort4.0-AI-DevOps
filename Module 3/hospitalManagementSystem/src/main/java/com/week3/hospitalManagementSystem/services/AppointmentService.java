package com.week3.hospitalManagementSystem.services;

import com.week3.hospitalManagementSystem.entities.Appointment;
import com.week3.hospitalManagementSystem.entities.Doctor;
import com.week3.hospitalManagementSystem.entities.Patient;
import com.week3.hospitalManagementSystem.repositories.AppointmentRepository;
import com.week3.hospitalManagementSystem.repositories.DoctorRepository;
import com.week3.hospitalManagementSystem.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment , Long patientId , Long doctorId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        // just by doing this the appointment will not save in db
        // the reason is now appointment is in transient state we need to move it to persistent state
        //? so we need to save this appointment

        appointmentRepository.save(appointment);

        return appointment;

    }// it is good practice to make @Transactional to the transaction like these because it either save all changes or rollback


}
