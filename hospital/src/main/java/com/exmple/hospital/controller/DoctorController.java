package com.exmple.hospital.controller;

import com.exmple.hospital.entity.Doctor;
import com.exmple.hospital.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    // 👨‍⚕️ Display all doctors
    @GetMapping("/doctors")
    public String getAllDoctors(Model model) {
        model.addAttribute("doctors", doctorRepository.findAll());
        return "doctors"; // maps to templates/doctors.html
    }

    // ➕ Add new doctor from form submission
    @PostMapping("/add-doctor")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctorRepository.save(doctor);
        return "redirect:/doctors";
    }
}
