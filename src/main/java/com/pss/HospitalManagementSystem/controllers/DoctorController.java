package com.pss.HospitalManagementSystem.controllers;

import com.pss.HospitalManagementSystem.models.Doctor;
import com.pss.HospitalManagementSystem.models.Patient;
import com.pss.HospitalManagementSystem.services.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private DoctorService doctorService;

    @GetMapping
    public Page<Doctor> getAllDoctors(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size){
        System.out.println("Fetching all Doctors");
        return doctorService.getAllDoctors(page, size);
    }

//    @GetMapping
//    public List<Doctor> getAllDoctors(){
//        System.out.println("Fetching all Doctors");
//        return doctorService.getAllDoctors();
//    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor){
        System.out.println("Doctor bill");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        System.out.println("Fetching doctor by ID: "+id);
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctorBy(@PathVariable Long id){
        System.out.println("Deleting doctor with ID: "+id);
        doctorService.deleteDoctor(id);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor){
        System.out.println("Updating doctor with ID: "+id);
        return doctorService.updateDoctor(id, doctor);
    }
}
