package com.pss.HospitalManagementSystem.services;

import com.pss.HospitalManagementSystem.models.Patient;
import com.pss.HospitalManagementSystem.repositories.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientRepository;

    public Page<Patient> getAllPatients(int page, int size){
        try {
            logger.info("Attempting to fetch all patients.");
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page, size);
            return patientRepository.findAll(pageable);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all patients: {}", e.getMessage());
            return null;
        }
    }

//    public List<Patient> getAllPatients(){
//        try {
//            logger.info("Attempting to fetch all patients.");
//            System.out.println("into service layer");
//            return patientRepository.findAll();
//        } catch (Exception e){
//            System.out.println("Error message: "+e.getMessage());
//            logger.error("An error occurred while fetching all patients: {}", e.getMessage());
//            return null;
//        }
//    }

    public Patient getPatientById (Long id){
        try {
            logger.info("Attempting to fetch patient with ID: {}", id);
            System.out.println("into service layer");
            Optional<Patient> optionalPatient = patientRepository.findById(id);
            return optionalPatient.orElse(null);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching patient with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Patient createPatient (Patient patient){
        try {
            logger.info("Attempting to create a new patient with details: {}", patient);
            System.out.println("into service layer");
            return patientRepository.save(patient);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while creating a new patient: {}", e.getMessage());
            return null;
        }
    }

    public void deletePatient (Long id){
        try {
            logger.info("Attempting to delete patient with ID: {}", id);
            System.out.println("into service layer");
            patientRepository.deleteById(id);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while deleting patient with ID {}: {}", id, e.getMessage());
        }
    }

    public Patient updatePatient (Long id, Patient updatedPatient){
        try {
            logger.info("Attempting to update patient with ID: {}", id);
            System.out.println("into service layer");
            Optional<Patient> existingPatient = patientRepository.findById(id);
            if(existingPatient.isPresent()){
                Patient p = existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());
                patientRepository.save(p);
                return updatedPatient;
            }
            else {
                logger.error("Patient with ID {} not found", id);
                return null;
            }
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while updating patient with ID {}: {}", id, e.getMessage());
            return null;
        }
    }
}