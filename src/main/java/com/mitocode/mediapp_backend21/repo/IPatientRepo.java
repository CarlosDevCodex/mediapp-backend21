package com.mitocode.mediapp_backend21.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mitocode.mediapp_backend21.model.Patient;

public interface IPatientRepo extends IGenericRepo<Patient, Integer>{
//IPatientRepo  a las operaciones comunis a la base de datos
//inteface solo hereda , no implementa solo una clase implementa


}
