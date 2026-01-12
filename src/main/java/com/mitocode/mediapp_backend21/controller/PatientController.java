package com.mitocode.mediapp_backend21.controller;

import org.springframework.web.bind.annotation.RestController;

import com.mitocode.mediapp_backend21.model.Patient;
import com.mitocode.mediapp_backend21.service.IPatientService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/patients") //los nombres de olos recursos rest  debe ser sustantivo y plural
public class PatientController {
    
  @Autowired
  private IPatientService service;

    @GetMapping
    public List<Patient> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public  Patient findById(@PathVariable("id") Integer id) {
        return service.findById(id);
    }

    @PostMapping()
    public Patient save(@RequestBody Patient patient) {
        return service.save(patient);
    }

    @PutMapping()
    public Patient update(@RequestBody Patient patient) {
        return service.save(patient);
    }


    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Integer id) {
         service.delete(id);
    }
 


    
}
