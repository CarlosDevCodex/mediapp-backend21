package com.mitocode.mediapp_backend21.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.mitocode.mediapp_backend21.model.Patient;
import com.mitocode.mediapp_backend21.repo.IGenericRepo;
import com.mitocode.mediapp_backend21.repo.IPatientRepo;
import com.mitocode.mediapp_backend21.service.IPatientService;

@Service
public class IPatientServiceImpl extends CRUDImpl<Patient, Integer> implements IPatientService {

   @Autowired
   private   IPatientRepo repo;

   @Override
   protected IGenericRepo<Patient, Integer> getRepo() {
        return repo;
   }

/*
 * 
 * @Override
 * public Patient save(Patient patient) {
 * return repo.save(patient);
 * }
 * 
 * @Override
 * public Patient update(Patient patient) {
 * return repo.save(patient);
 * }
 * 
 * @Override
 * public Patient findById(Integer id) {
 * Optional<Patient> op = repo.findById(id);
 * return op.isPresent()? op.get() : new Patient();
 * }
 * 
 * @Override
 * public List<Patient> findAll() {
 * return repo.findAll();
 * }
 * 
 * @Override
 * public void delete(Integer id) {
 * repo.deleteById(id);
 * }
 */


}
