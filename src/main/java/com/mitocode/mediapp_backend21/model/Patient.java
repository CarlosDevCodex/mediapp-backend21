package com.mitocode.mediapp_backend21.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
//@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPatient;

    @Column(length = 70, nullable = false)
    private String firstName;

    @Column(length = 78, nullable = false)
    private String lastName;
    
    @Column(length = 8, nullable = false)
    private String dni;
    
    @Column(length = 30, nullable = false) 
    private String address;
    
    @Column(length = 9)
    private String phone;
    
    @Column(length = 20)
    private String email;



}
