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

        Patient p1=patientRepository.findById(3L).orElseThrow();
        Patient p2=patientRepository.findById(3L).orElseThrow();

        System.out.println(p1+ " "+ p2);
        // due to transactional annotation -  patient object is fetched single time from the DB and store in Persistence Context , and if the same is fetched again it get from Persistence Context
        System.out.println(p1==p2);

       // p1.setName("Random name");
        //? here the above  if we change any property of the object or can say if we dirty the object and if the object is store into the persistence context then when the function is completed(Transaction completed/commited) then at the end, if any dirtied is happened it sync that object with the real database and run the update query at the end automatically
    }

    @Transactional
    public void deletePatient(Long patientId){
        patientRepository.findById(patientId).orElseThrow();
        patientRepository.deleteById(patientId);
    }
}

// Note - The persisted data is always present into Persistence context space - the persistent context is very imp when we are into a session on transaction then all the data of that session will go into persistent context only, it will help to manage DB connection  effectively like if data is present into this context then no any new DB connection and query hit requires it take data from this context