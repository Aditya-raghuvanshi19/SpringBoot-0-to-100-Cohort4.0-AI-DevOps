package com.week3.hospitalManagementSystem;

import com.week3.hospitalManagementSystem.dto.BloodGroupStats;
import com.week3.hospitalManagementSystem.dto.CPatientInfo;
import com.week3.hospitalManagementSystem.dto.IPatientInfo;
import com.week3.hospitalManagementSystem.entities.Patient;
import com.week3.hospitalManagementSystem.repositories.PatientRepository;
import com.week3.hospitalManagementSystem.services.PatientServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientServices patientServices;

    @Test
    public void testPatient(){
       // List<Patient> patientList = patientRepository.findAll();

        //? two way of using the DTO - 1 - by interface , 2 - by concrete class
//        List<IPatientInfo> patientInfoList = patientRepository.getAllPatientInfo(); // this list is read only we can not modify data because for this interface a proxy class will create and that class object will use to read the data , their is no any concrete class

//        List<CPatientInfo> cPatientInfos = patientRepository.getAllPatientInfoConcrete();  // here is concrete class, and we can do whatever we want

//        List<BloodGroupStats> bloodGroupStatsList = patientRepository.getBloodGroupStats();
//        for(BloodGroupStats p:bloodGroupStatsList){
//           System.out.println(p.getId() + " " + p.getName() + " " + p.getEmail()); for interface
//            System.out.println(p);
//        }

//        Patient patient = new Patient(); // it is in transient state
//        patientRepository.save(patient); // now it went into persistent state (the save method in background used the persist method )
//
//        int rowsAffected = patientRepository.updatePatientNameWithId("Aditya" , 1L);
//        System.out.println(rowsAffected);

        patientServices.testPatientTransaction();

    }
    public void getAllPatient(){
        //List<Patient> patientList = patientRepository.findAll();
        List<Patient> patientList = patientRepository.getAllPatientWithAppointments();
        for (var p:patientList){
            System.out.println(p);
        }
    }


}
