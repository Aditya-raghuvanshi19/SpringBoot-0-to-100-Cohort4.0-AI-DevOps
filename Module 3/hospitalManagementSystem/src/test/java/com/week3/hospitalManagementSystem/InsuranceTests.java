package com.week3.hospitalManagementSystem;

import com.week3.hospitalManagementSystem.entities.Appointment;
import com.week3.hospitalManagementSystem.entities.Insurance;
import com.week3.hospitalManagementSystem.services.AppointmentService;
import com.week3.hospitalManagementSystem.services.InsuranceService;
import com.week3.hospitalManagementSystem.services.PatientServices;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private PatientServices patientServices;

    @Test
    public void testAssignInsuranceToPatient(){

        Insurance insurance = Insurance.builder()
                .provider("ICIC Ergo")
                .policyNumber("icic_456")
                .validUntil(LocalDate.of(2030,1,1))
                .build();
        // at this stage insurance is in transient state and, without converting it into persistent state it can not store into a persistent state entity like patient , so for this conversion we use cascading
      var updatedInsurance=insuranceService.assignInsuranceToPatient(insurance,5L);

       System.out.println(updatedInsurance);

//        patientServices.deletePatient(1L);

        var patient = insuranceService.removeInsuranceOfAPatient(5L);
        System.out.println(patient);
    }

   // @Test
    public void testCreateAppointment(){

        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,1,14,0,0)).reason("Lungs problem") . build();
         //? till now, it is in transient state not saved in the DB

       //var updatedAppointment =  appointmentService.createNewAppointment(appointment,4L,1L);
       // System.out.println(updatedAppointment);

        patientServices.deletePatient(2L); // in the hibernate side it firST RUN the select query to find the appointment and if their relationship is with other table then it will check their cascading type defined and perform the operation with all the tables related to that and delete that appointment 
    }


}
