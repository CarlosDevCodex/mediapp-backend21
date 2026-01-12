package com.mitocode.mediapp_backend21.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.mitocode.mediapp_backend21.model.Medic;
import com.mitocode.mediapp_backend21.repo.IGenericRepo;
import com.mitocode.mediapp_backend21.repo.IMedicRepo;
import com.mitocode.mediapp_backend21.service.IMedicService;

@Service
public class IMedicServiceImpl extends CRUDImpl<Medic, Integer> implements IMedicService {

   @Autowired
   private   IMedicRepo repo;

   @Override
   protected IGenericRepo<Medic, Integer> getRepo() {
       return repo;
   }


   /*
 * 
 * @Override
 * public Medic save(Medic Medic) {
 * return repo.save(Medic);
 * }
 * 
 * @Override
 * public Medic update(Medic Medic) {
 * return repo.save(Medic);
 * }
 * 
 * @Override
 * public Medic findById(Integer id) {
 * Optional<Medic> op = repo.findById(id);
 * return op.isPresent()? op.get() : new Medic();
 * }
 * 
 * @Override
 * public List<Medic> findAll() {
 * return repo.findAll();
 * }
 * 
 * @Override
 * public void delete(Integer id) {
 * repo.deleteById(id);
 * }
 */
}
