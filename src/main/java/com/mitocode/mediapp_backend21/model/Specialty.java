package com.mitocode.mediapp_backend21.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Specialty {
      
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private  Integer idSpecialy;
     
    @Column(nullable = false, length = 50)
    private  String  nombre;

    @Column(nullable = false, length = 50)
    private  String  description;
   
     

}
