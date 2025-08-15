package com.pss.HospitalManagementSystem.controllers;

import com.pss.HospitalManagementSystem.models.Appointment;
import com.pss.HospitalManagementSystem.services.AppointmentService;
import com.pss.HospitalManagementSystem.services.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private WebhookService webhookService;

    @GetMapping
    public Page<Appointment> getAllAppointments(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size){
        System.out.println("Fetching all appointments");
        return appointmentService.getAllAppointments(page, size);
    }

//    @GetMapping
//    public List<Appointment> getAllAppointments(){
//        System.out.println("Fetching all appointments");
//        return appointmentService.getAllAppointments();
//    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment){
        System.out.println("Creating appointment");

//        Prepare the webhook payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId", appointment.getId());
        payload.put("patientId", appointment.getPatientId());
        payload.put("doctorId", appointment.getDoctorId());
        payload.put("appointmentDate", appointment.getDate());

//        send the webhook
        String webhookUrl = "http://localhost:8081/webhook"; // replace with your actual webhook url
        webhookService.sendWebhook(webhookUrl, payload);

        return appointmentService.createAppointment(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id){
        System.out.println("Fetching appointment by ID: "+id);
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id){
        System.out.println("Deleting appointment with ID: "+id);
        appointmentService.deleteAppointment(id);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment){
        System.out.println("Updating appointment with ID: "+id);
        return appointmentService.updateAppointment(id, appointment);
    }


}
