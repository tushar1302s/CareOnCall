package com.exmple.hospital.controller;

import com.exmple.hospital.entity.Patient;
import com.exmple.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    // 🧍 Display all patients
    @GetMapping("/patients")
    public String getAllPatients(Model model) {
        model.addAttribute("patients", patientRepository.findAll());
        return "patients"; // maps to templates/patients.html
    }

    // ➕ Add new patient from form submission
    @PostMapping("/add-patient")
    public String addPatient(@ModelAttribute Patient patient) {
        patientRepository.save(patient);
        return "redirect:/patients";
    }
}
