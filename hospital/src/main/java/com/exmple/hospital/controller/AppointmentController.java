package com.exmple.hospital.controller;

import com.exmple.hospital.entity.Appointment;
import com.exmple.hospital.entity.Doctor;
import com.exmple.hospital.entity.Patient;
import com.exmple.hospital.repository.AppointmentRepository;
import com.exmple.hospital.repository.DoctorRepository;
import com.exmple.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    // 🧾 View all appointments (server-rendered HTML page)
    @GetMapping("/appointments")
    public String getAllAppointments(Model model) {
        model.addAttribute("appointments", appointmentRepository.findAll());
        model.addAttribute("doctors", doctorRepository.findAll());
        model.addAttribute("patients", patientRepository.findAll());
        return "appointments"; // maps to src/main/resources/templates/appointments.html
    }

    // 🗓️ Add new appointment
    @PostMapping("/add-appointment")
    public String addAppointment(@RequestParam Long doctorId,
                                 @RequestParam Long patientId,
                                 @RequestParam String dateTime) {

        Appointment appointment = new Appointment();

        // Fetch Doctor and Patient
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        Patient patient = patientRepository.findById(patientId).orElse(null);

        // Set fields
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(LocalDateTime.parse(dateTime)); // ISO-8601 format e.g. "2025-11-07T10:00"

        // Save appointment
        appointmentRepository.save(appointment);

        return "redirect:/appointments"; // reload page with updated data
    }
}
