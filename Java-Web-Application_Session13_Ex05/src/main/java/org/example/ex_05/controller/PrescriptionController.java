package org.example.ex_05.controller;

import jakarta.validation.Valid;
import org.example.ex_05.dao.PrescriptionDAO;
import org.example.ex_05.model.entity.Prescription;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionDAO prescriptionDAO;

    @GetMapping
    public String listPrescriptions(Model model) {
        List<Prescription> prescriptions = prescriptionDAO.findAll();
        model.addAttribute("prescriptions", prescriptions);
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Prescription prescription = prescriptionDAO.findById(id);
        if (prescription == null) {
            return "redirect:/prescriptions";
        }
        model.addAttribute("prescription", prescription);
        return "form";
    }

    @PostMapping("/save")
    public String savePrescription(@Valid @ModelAttribute("prescription") Prescription prescription,
                                   BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "form";
        }

        if (prescription.getPrescriptionDate() == null) {
            prescription.setPrescriptionDate(new Date());
        }

        prescriptionDAO.save(prescription);
        return "redirect:/prescriptions";
    }

    @GetMapping("/delete/{id}")
    public String deletePrescription(@PathVariable Integer id) {
        prescriptionDAO.delete(id);
        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String searchPrescriptions(@RequestParam("patientId") Integer patientId, Model model) {
        List<Prescription> prescriptions = prescriptionDAO.findByPatientId(patientId);
        model.addAttribute("prescriptions", prescriptions);
        model.addAttribute("searchPatientId", patientId);
        return "list";
    }

    @GetMapping("/detail/{id}")
    public String showDetail(@PathVariable Integer id, Model model) {
        Prescription prescription = prescriptionDAO.findById(id);
        if (prescription == null) {
            return "redirect:/prescriptions";
        }
        model.addAttribute("prescription", prescription);
        return "detail";
    }
}