package com.week3.hospitalManagementSystem.services;

import com.week3.hospitalManagementSystem.entities.Patient;
import com.week3.hospitalManagementSystem.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServices {

    private final PatientRepository patientRepository;

    @Transactional
    public void testPatientTransaction(){

        Patient p1=patientRepository.findById(1L).orElseThrow();
        Patient p2=patientRepository.findById(1L).orElseThrow();

        // due to transactional patient object is fetched single time from the DB and store in Persistence Context , and if the same is fetched again it get from Persistence Context
        System.out.println(p1==p2);

        // p1.setId(5L);
        //? here the above if we change any property of the object or can say if we dirty the object and if the object is store into the persistence context then when the function is completed(Transaction completed) then at the end if any dirtied is happened it sync that object with the real database and run the update query at the end
    }
}
