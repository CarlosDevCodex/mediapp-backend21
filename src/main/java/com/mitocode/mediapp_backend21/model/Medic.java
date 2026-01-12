package com.mitocode.mediapp_backend21.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private   Integer   idMedic;

    @Column(nullable = false, length = 70)
    private String firstName;
    
    @Column(nullable = false, length = 70)
    private String lastName;
    
    @Column(nullable = false, length = 12, unique = true)
    private String cmp;

    private String photoUrl;


}
