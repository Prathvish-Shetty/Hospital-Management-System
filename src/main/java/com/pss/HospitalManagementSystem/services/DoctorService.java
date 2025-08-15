package com.pss.HospitalManagementSystem.services;

import com.pss.HospitalManagementSystem.models.Doctor;
import com.pss.HospitalManagementSystem.repositories.DoctorRepository;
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
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private DoctorRepository doctorRepository;

    public Page<Doctor> getAllDoctors(int page, int size){
        try {
            logger.info("Attempting to fetch all doctors.");
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page, size);
            return doctorRepository.findAll(pageable);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all doctors: {}", e.getMessage());
            return null;
        }
    }

//    public List<Doctor> getAllDoctors(){
//        try {
//            logger.info("Attempting to fetch all doctors.");
//            System.out.println("into service layer");
//            return doctorRepository.findAll();
//        } catch (Exception e){
//            System.out.println("Error message: "+e.getMessage());
//            logger.error("An error occurred while fetching all doctors: {}", e.getMessage());
//            return null;
//        }
//    }

    public Doctor getDoctorById (Long id){
        try {
            logger.info("Attempting to fetch doctor with ID: {}", id);
            System.out.println("into service layer");
            Optional<Doctor> optionalDoctor = doctorRepository.findById(id);
            return optionalDoctor.orElse(null);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching doctor with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Doctor createDoctor (Doctor doctor){
        try {
            logger.info("Attempting to create a new doctor with details: {}", doctor);
            System.out.println("into service layer");
            return doctorRepository.save(doctor);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while creating a new doctor: {}", e.getMessage());
            return null;
        }
    }

    public void deleteDoctor (Long id){
        try {
            logger.info("Attempting to delete doctor with ID: {}", id);
            System.out.println("into service layer");
            doctorRepository.deleteById(id);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while deleting doctor with ID {}: {}", id, e.getMessage());
        }
    }

    public Doctor updateDoctor (Long id, Doctor updatedDoctor){
        try {
            logger.info("Attempting to update doctor with ID: {}", id);
            System.out.println("into service layer");
            Optional<Doctor> existingDoctor = doctorRepository.findById(id);
            if(existingDoctor.isPresent()){
                Doctor d = existingDoctor.get();
                d.setName(updatedDoctor.getName());
                d.setSpeciality(updatedDoctor.getSpeciality());
                doctorRepository.save(d);
                return updatedDoctor;
            } else {
                logger.error("Doctor with ID {} not found", id);
                return null;
            }
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while updating doctor with ID {}: {}", id, e.getMessage());
            return null;
        }
    }
}