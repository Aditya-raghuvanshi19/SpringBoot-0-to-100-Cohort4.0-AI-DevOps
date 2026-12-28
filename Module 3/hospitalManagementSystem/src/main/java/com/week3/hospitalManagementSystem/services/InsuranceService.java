package com.week3.hospitalManagementSystem.services;

import com.week3.hospitalManagementSystem.entities.Insurance;
import com.week3.hospitalManagementSystem.entities.Patient;
import com.week3.hospitalManagementSystem.repositories.InsuranceRepository;
import com.week3.hospitalManagementSystem.repositories.PatientRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;

    @Transactional // - it will create a whole persistent context for this entire transaction which will happens in this function - assignInsuranceToPatient , no separate context for each entity
    public Insurance assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        // it will create the insurance and will store that insurance into the DB , by provided insurance object, because to move the insurance into the same transient state as what patient is already is.
        patient.setInsurance(insurance); // data dirtied, so it will sync with the db and db got update , in this process as the data got dirtied it will create the insurance in persistent context by the provided transaction annotation and will store into the insurance table of the DB

        insurance.setPatient(patient);//optional, done to maintain bidirectional mapping

        return insurance;
    }

    @Transactional
    public Insurance updateInsuranceOfPatient(Insurance insurance , Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        return insurance;
    }

    @Transactional
    public Patient removeInsuranceOfAPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return patient;
    }



}
