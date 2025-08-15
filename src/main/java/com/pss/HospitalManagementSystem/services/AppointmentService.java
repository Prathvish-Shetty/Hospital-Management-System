package com.pss.HospitalManagementSystem.services;

import com.pss.HospitalManagementSystem.models.Appointment;
import com.pss.HospitalManagementSystem.repositories.AppointmentRepository;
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
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Page<Appointment> getAllAppointments(int page, int size){
        try {
            logger.info("Attempting to fetch all appointments.");
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page, size);
            return appointmentRepository.findAll(pageable);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all appointments: {}", e.getMessage());
            return null;
        }
    }

//    public List<Appointment> getAllAppointments(){
//        try {
//            logger.info("Attempting to fetch all appointments.");
//            System.out.println("into service layer");
//            return appointmentRepository.findAll();
//        } catch (Exception e){
//            System.out.println("Error message: "+e.getMessage());
//            logger.error("An error occurred while fetching all appointments: {}", e.getMessage());
//            return null;
//        }
//    }

    public Appointment getAppointmentById (Long id){
        try {
            logger.info("Attempting to fetch appointment with ID: {}", id);
            System.out.println("into service layer");
            Optional<Appointment> optionalAppointment = appointmentRepository.findById(id);
            return optionalAppointment.orElse(null);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching appointment with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Appointment createAppointment (Appointment appointment){
        try {
            logger.info("Attempting to create a new appointment with details: {}", appointment);
            System.out.println("into service layer");
            return appointmentRepository.save(appointment);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while creating a new appointment: {}", e.getMessage());
            return null;
        }
    }

    public void deleteAppointment (Long id){
        try {
            logger.info("Attempting to delete appointment with ID: {}", id);
            System.out.println("into service layer");
            appointmentRepository.deleteById(id);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while deleting appointment with ID {}: {}", id, e.getMessage());
        }
    }

    public Appointment updateAppointment (Long id, Appointment updatedAppointment){
        try {
            logger.info("Attempting to update appointment with ID: {}", id);
            System.out.println("into service layer");
            Optional<Appointment> existingPatient = appointmentRepository.findById(id);
            if(existingPatient.isPresent()){
                Appointment a = existingPatient.get();
                a.setDate(updatedAppointment.getDate());
                a.setDoctorId(updatedAppointment.getDoctorId());
                a.setPatientId(updatedAppointment.getPatientId());
                appointmentRepository.save(a);
                return updatedAppointment;
            }
            else {
                logger.error("Patient with ID {} not found", id);
                return null;
            }
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while updating appointment with ID {}: {}", id, e.getMessage());
            return null;
        }
    }
}